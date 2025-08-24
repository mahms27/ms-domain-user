
package com.nisum.msdomainuser.adapters.out.security;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BCryptPasswordHasherTest {

    @Test
    void hashesAndDoesNotEqualRaw() {
        var hasher = new BCryptPasswordHasher();
        String raw = "Abcdef12";
        String hashed = hasher.hash(raw);
        assertNotEquals(raw, hashed);
        assertTrue(hashed.startsWith("$2"));
    }
}
