
package com.nisum.msdomainuser.domain.exception;

public class InvalidPasswordFormatException extends RuntimeException {
    public InvalidPasswordFormatException() {
        super("Password con formato inválido");
    }
}
