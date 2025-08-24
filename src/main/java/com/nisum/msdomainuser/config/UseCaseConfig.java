
package com.nisum.msdomainuser.config;

import com.nisum.msdomainuser.domain.port.in.CreateUserUseCase;
import com.nisum.msdomainuser.domain.port.out.IssueTokenPort;
import com.nisum.msdomainuser.domain.port.out.LoadUserByEmailPort;
import com.nisum.msdomainuser.domain.port.out.PasswordHasher;
import com.nisum.msdomainuser.domain.port.out.SaveUserPort;
import com.nisum.msdomainuser.domain.service.CreateUserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {
    @Bean
    CreateUserUseCase createUserUseCase(
            LoadUserByEmailPort load,
            SaveUserPort save,
            IssueTokenPort token,
            PasswordHasher hasher,
            ValidationProperties props
    ) {
        return new CreateUserService(load, save, token, props);
    }
}
