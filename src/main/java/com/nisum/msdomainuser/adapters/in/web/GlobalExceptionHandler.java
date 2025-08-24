package com.nisum.msdomainuser.adapters.in.web;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;

import java.sql.SQLException;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

  private ResponseEntity<Map<String, String>> msg(String texto, HttpStatus status) {
    return ResponseEntity.status(status).body(Map.of("mensaje", texto));
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<Map<String, String>> handleMethodArgumentNotValid(MethodArgumentNotValidException ex) {
    FieldError fe = ex.getBindingResult().getFieldError();
    String m = (fe != null && fe.getDefaultMessage() != null) ? fe.getDefaultMessage() : "Solicitud inválida";
    return msg(m, HttpStatus.BAD_REQUEST);
  }

  @ExceptionHandler(BindException.class)
  public ResponseEntity<Map<String, String>> handleBindException(BindException ex) {
    FieldError fe = ex.getBindingResult().getFieldError();
    String m = (fe != null && fe.getDefaultMessage() != null) ? fe.getDefaultMessage() : "Solicitud inválida";
    return msg(m, HttpStatus.BAD_REQUEST);
  }

  @ExceptionHandler(ConstraintViolationException.class)
  public ResponseEntity<Map<String, String>> handleConstraintViolation(ConstraintViolationException ex) {
    String m = ex.getConstraintViolations().stream()
            .map(ConstraintViolation::getMessage)
            .findFirst().orElse("Solicitud inválida");
    return msg(m, HttpStatus.BAD_REQUEST);
  }

  @ExceptionHandler(DataIntegrityViolationException.class)
  public ResponseEntity<Map<String, String>> handleDataIntegrity(DataIntegrityViolationException ex) {
    if (isUniqueEmailViolation(ex)) {
      return msg("El correo ya registrado", HttpStatus.BAD_REQUEST);
    }
    return msg("Solicitud inválida", HttpStatus.BAD_REQUEST);
  }

  @ExceptionHandler({ HttpMessageNotReadableException.class, MethodArgumentTypeMismatchException.class })
  public ResponseEntity<Map<String, String>> handleParsing(Exception ex) {
    return msg("Solicitud inválida", HttpStatus.BAD_REQUEST);
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<Map<String, String>> handleGeneric(Exception ex) {
    return msg("Solicitud inválida", HttpStatus.BAD_REQUEST);
  }


  private boolean isUniqueEmailViolation(Throwable t) {
    Throwable cur = t;
    while (cur != null) {
      if (cur instanceof SQLException sqlEx) {
        String state = sqlEx.getSQLState();
        if ("23505".equals(state)) return true;
      }
      String msg = cur.getMessage();
      if (msg != null) {
        String lower = msg.toLowerCase();
        if (lower.contains("users") && lower.contains("email") && (lower.contains("unique") || lower.contains("uk") || lower.contains("constraint"))) {
          return true;
        }
        if (lower.contains("unique index") && lower.contains("users") && lower.contains("email")) {
          return true;
        }
        if (lower.contains("violates unique constraint") && lower.contains("email")) {
          return true;
        }
      }
      cur = cur.getCause();
    }
    return false;
  }
}
