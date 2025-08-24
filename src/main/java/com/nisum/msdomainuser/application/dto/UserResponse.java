
package com.nisum.msdomainuser.application.dto;

import java.time.Instant;
import java.util.UUID;

public record UserResponse(
        UUID id, String name, String email,
        Instant created, Instant modified, Instant last_login,
        String token, boolean isactive
) {
    public record PhoneResponse(String number, String citycode, String contrycode) {}
}
