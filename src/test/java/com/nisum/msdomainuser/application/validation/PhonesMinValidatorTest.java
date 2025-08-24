
package com.nisum.msdomainuser.application.validation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

class PhonesMinValidatorTest {

    @Test
    void validWhenSizeIsEnough() {
        PhonesMinValidator v = new PhonesMinValidator();
        v.initialize(new PhonesMin() {
            @Override public Class<? extends java.lang.annotation.Annotation> annotationType() { return PhonesMin.class; }
            @Override public int min() { return 1; }
            @Override public String message() { return "Debe registrar al menos un teléfono"; }
            @Override public Class<?>[] groups() { return new Class<?>[0]; }
            @Override public Class<? extends jakarta.validation.Payload>[] payload() { return new Class[0]; }
        });
        assertTrue(v.isValid(List.of("uno"), null));
    }

    @Test
    void invalidWhenEmpty() {
        PhonesMinValidator v = new PhonesMinValidator();
        v.initialize(new PhonesMin() {
            @Override public Class<? extends java.lang.annotation.Annotation> annotationType() { return PhonesMin.class; }
            @Override public int min() { return 2; }
            @Override public String message() { return "Debe registrar al menos un teléfono"; }
            @Override public Class<?>[] groups() { return new Class<?>[0]; }
            @Override public Class<? extends jakarta.validation.Payload>[] payload() { return new Class[0]; }
        });
        assertFalse(v.isValid(List.of("uno"), null));
    }
}
