package com.nisum.msdomainuser.application.validation;

import com.nisum.msdomainuser.config.ValidationProperties;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.stereotype.Component;

import java.util.regex.Pattern;

@Component
public class ValidEmailValidator implements ConstraintValidator<ValidEmail, String> {

  private final ValidationProperties props;

  public ValidEmailValidator(ValidationProperties props) {
    this.props = props;
  }

  @Override
  public boolean isValid(String value, ConstraintValidatorContext context) {
    if (value == null) return true;
    String regex = props.getEmailRegex();
    if (regex == null || regex.isBlank()) {
      regex = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
    }
    return Pattern.compile(regex).matcher(value).matches();
  }
}
