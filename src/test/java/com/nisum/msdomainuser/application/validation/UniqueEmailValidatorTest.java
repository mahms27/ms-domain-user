package com.nisum.msdomainuser.application.validation;


import com.nisum.msdomainuser.adapters.out.jpa.SpringDataUserRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UniqueEmailValidatorTest {

    @Test
    void isValid_returnsTrue_whenEmailIsNull() {
        SpringDataUserRepository repo = mock(SpringDataUserRepository.class);
        UniqueEmailValidator validator = new UniqueEmailValidator(repo);

        assertTrue(validator.isValid(null, null));
        verifyNoInteractions(repo);
    }

    @Test
    void isValid_returnsTrue_whenEmailDoesNotExist() {
        SpringDataUserRepository repo = mock(SpringDataUserRepository.class);
        when(repo.existsByEmail("nuevo@correo.com")).thenReturn(false);

        UniqueEmailValidator validator = new UniqueEmailValidator(repo);

        assertTrue(validator.isValid("nuevo@correo.com", null));
        verify(repo).existsByEmail("nuevo@correo.com");
    }

    @Test
    void isValid_returnsFalse_whenEmailAlreadyExists() {
        SpringDataUserRepository repo = mock(SpringDataUserRepository.class);
        when(repo.existsByEmail("existe@correo.com")).thenReturn(true);

        UniqueEmailValidator validator = new UniqueEmailValidator(repo);

        assertFalse(validator.isValid("existe@correo.com", null));
        verify(repo).existsByEmail("existe@correo.com");
    }
}
