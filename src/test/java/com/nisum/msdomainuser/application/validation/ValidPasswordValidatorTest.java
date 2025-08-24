
package com.nisum.msdomainuser.application.validation;

import com.nisum.msdomainuser.config.ValidationProperties;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ValidPasswordValidatorTest {

    @Test
    void acceptsValidPassword() {
        ValidationProperties p = new ValidationProperties();
        p.setPasswordRegex("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{8,}$");
        var v = new ValidPasswordValidator(p);
        assertTrue(v.isValid("Abcdef12", null));
    }

    @Test
    void rejectsInvalidPassword() {
        ValidationProperties p = new ValidationProperties();
        p.setPasswordRegex("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{8,}$");
        var v = new ValidPasswordValidator(p);
        assertFalse(v.isValid("abcdef12", null));
    }
}
