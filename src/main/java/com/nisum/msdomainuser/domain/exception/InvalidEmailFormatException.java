
package com.nisum.msdomainuser.domain.exception;

public class InvalidEmailFormatException extends RuntimeException {
    public InvalidEmailFormatException() {
        super("Email con formato inválido");
    }
}
