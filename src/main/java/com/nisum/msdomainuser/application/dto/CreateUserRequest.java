package com.nisum.msdomainuser.application.dto;

import com.nisum.msdomainuser.application.validation.PhonesMin;
import com.nisum.msdomainuser.application.validation.UniqueEmail;
import com.nisum.msdomainuser.application.validation.ValidEmail;
import com.nisum.msdomainuser.application.validation.ValidPassword;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record CreateUserRequest(
        @NotBlank(message = "El nombre es obligatorio")
        String name,

        @NotBlank(message = "El correo es obligatorio")
        @ValidEmail(message = "El correo no es válido")
        @UniqueEmail(message = "El correo ya fue registrado")
        String email,

        @NotBlank(message = "La contraseña es obligatoria")
        @ValidPassword(message = "La contraseña no cumple la política")
        String password,

        @NotNull(message = "Debe registrar al menos un teléfono")
        @PhonesMin(min = 1, message = "Debe registrar al menos un teléfono")
        @Valid
        List<PhoneRequest> phones
) { }
