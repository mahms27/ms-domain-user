
package com.nisum.msdomainuser.domain.port.out;

import com.nisum.msdomainuser.domain.model.User;
import java.util.Optional;

public interface LoadUserByEmailPort {
    Optional<User> findByEmail(String email);
}
