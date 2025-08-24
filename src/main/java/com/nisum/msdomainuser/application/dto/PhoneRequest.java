package com.nisum.msdomainuser.application.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;

public record PhoneRequest(
        @NotBlank(message = "El número es obligatorio")
        String number,
        @NotBlank(message = "El citycode es obligatorio")
        String citycode,
        @JsonProperty("contrycode")
        @NotBlank(message = "El contrycode es obligatorio")
        String countrycode
) { }
