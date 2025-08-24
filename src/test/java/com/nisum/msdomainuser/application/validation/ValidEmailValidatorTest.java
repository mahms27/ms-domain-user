
package com.nisum.msdomainuser.application.validation;

import com.nisum.msdomainuser.config.ValidationProperties;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ValidEmailValidatorTest {

    @Test
    void acceptsValidEmail() {
        ValidationProperties p = new ValidationProperties();
        p.setEmailRegex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
        var v = new ValidEmailValidator(p);
        assertTrue(v.isValid("user@example.com", null));
    }

    @Test
    void rejectsInvalidEmail() {
        ValidationProperties p = new ValidationProperties();
        p.setEmailRegex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
        var v = new ValidEmailValidator(p);
        assertFalse(v.isValid("not-an-email", null));
    }
}
