
package com.nisum.msdomainuser.domain.port.out;

public interface PasswordHasher {
    String hash(String raw);
}
