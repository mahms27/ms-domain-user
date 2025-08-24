
package com.nisum.msdomainuser.domain.port.in;

import com.nisum.msdomainuser.application.dto.CreateUserRequest;
import com.nisum.msdomainuser.application.dto.UserResponse;

public interface CreateUserUseCase {
    UserResponse create(CreateUserRequest request);
}
