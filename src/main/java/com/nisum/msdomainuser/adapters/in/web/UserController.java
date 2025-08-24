
package com.nisum.msdomainuser.adapters.in.web;

import com.nisum.msdomainuser.application.dto.CreateUserRequest;
import com.nisum.msdomainuser.domain.port.in.CreateUserUseCase;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value="/api/v1/users", produces = MediaType.APPLICATION_JSON_VALUE)
public class UserController {
  private final CreateUserUseCase createUser;

  public UserController(CreateUserUseCase createUser) {
    this.createUser = createUser;
  }

  @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
  @ResponseStatus(HttpStatus.CREATED)
  public Object register(@RequestBody @Valid CreateUserRequest request) {
    return createUser.create(request);
  }
}
