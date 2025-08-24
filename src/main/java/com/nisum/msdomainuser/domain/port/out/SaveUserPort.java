
package com.nisum.msdomainuser.domain.port.out;

import com.nisum.msdomainuser.domain.model.User;

public interface SaveUserPort {
    User save(User user);
}
