
package com.nisum.msdomainuser.domain.service;

import com.nisum.msdomainuser.config.ValidationProperties;
import com.nisum.msdomainuser.application.dto.CreateUserRequest;
import com.nisum.msdomainuser.application.dto.UserResponse;
import com.nisum.msdomainuser.application.mapper.UserMapper;
import com.nisum.msdomainuser.domain.exception.EmailAlreadyRegisteredException;
import com.nisum.msdomainuser.domain.exception.InvalidEmailFormatException;
import com.nisum.msdomainuser.domain.exception.InvalidPasswordFormatException;
import com.nisum.msdomainuser.domain.model.User;
import com.nisum.msdomainuser.domain.port.in.CreateUserUseCase;
import com.nisum.msdomainuser.domain.port.out.IssueTokenPort;
import com.nisum.msdomainuser.domain.port.out.LoadUserByEmailPort;
import com.nisum.msdomainuser.domain.port.out.SaveUserPort;

import java.time.Instant;
import java.util.UUID;
import java.util.regex.Pattern;

public class CreateUserService implements CreateUserUseCase {

    private final LoadUserByEmailPort loadUser;
    private final SaveUserPort saveUser;
    private final IssueTokenPort issueToken;
    private final ValidationProperties props;

    public CreateUserService(LoadUserByEmailPort loadUser,
                             SaveUserPort saveUser,
                             IssueTokenPort issueToken,
                             ValidationProperties props) {
        this.loadUser = loadUser;
        this.saveUser = saveUser;
        this.issueToken = issueToken;
        this.props = props;
    }

    @Override
    public UserResponse create(CreateUserRequest req) {
        if (!Pattern.matches(props.getEmailRegex(), req.email())) {
            throw new InvalidEmailFormatException();
        }
        if (!Pattern.matches(props.getPasswordRegex(), req.password())) {
            throw new InvalidPasswordFormatException();
        }
        loadUser.findByEmail(req.email()).ifPresent(u -> { throw new EmailAlreadyRegisteredException(); });

        var now = Instant.now();
        var user = new User();
        user.setId(UUID.randomUUID());
        user.setName(req.name());
        user.setEmail(req.email());
        user.setPhones(UserMapper.toDomainPhones(req.phones()));
        user.setCreated(now);
        user.setModified(now);
        user.setLastLogin(now);
        user.setActive(true);

        var token = issueToken.issueFor(user);
        user.setToken(token);

        var saved = saveUser.save(user);
        return UserMapper.toResponse(saved);
    }
}
