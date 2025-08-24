
package com.nisum.msdomainuser.domain.exception;

public class EmailAlreadyRegisteredException extends RuntimeException {
    public EmailAlreadyRegisteredException() {
        super("El correo ya fue registrado");
    }
}
