
package com.nisum.msdomainuser.adapters.in.web;

import com.nisum.msdomainuser.application.dto.UserResponse;
import com.nisum.msdomainuser.config.ValidationProperties;
import com.nisum.msdomainuser.domain.port.in.CreateUserUseCase;
import com.nisum.msdomainuser.application.validation.ValidEmailValidator;
import com.nisum.msdomainuser.application.validation.ValidPasswordValidator;
import com.nisum.msdomainuser.application.validation.PhonesMinValidator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;
import org.springframework.validation.beanvalidation.SpringConstraintValidatorFactory;

import java.time.Instant;
import java.util.UUID;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = UserController.class)
@AutoConfigureMockMvc(addFilters = false)
@Import({
        GlobalExceptionHandler.class,
        ValidEmailValidator.class,
        ValidPasswordValidator.class,
        PhonesMinValidator.class,
        UserControllerTest.TestConfig.class
})
class UserControllerTest {

    @TestConfiguration
    static class TestConfig {
        @Bean @Primary
        ValidationProperties validationProperties() {
            ValidationProperties p = new ValidationProperties();
            p.setEmailRegex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
            p.setPasswordRegex("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{8,}$");
            return p;
        }

        @Bean
        LocalValidatorFactoryBean defaultValidator(ConfigurableListableBeanFactory beanFactory) {
            LocalValidatorFactoryBean factoryBean = new LocalValidatorFactoryBean();
            factoryBean.setConstraintValidatorFactory(new SpringConstraintValidatorFactory(beanFactory));
            return factoryBean;
        }
    }

    @Autowired
    private MockMvc mvc;

    @MockBean
    private CreateUserUseCase createUser;

    @Test
    @DisplayName("201 cuando el request es válido")
    void createdWhenValid() throws Exception {
        var id = UUID.randomUUID();
        var now = Instant.now();
        var response = new UserResponse(id, "Juan Rodriguez", "juan@rodriguez.org",
                now, now, now, "JWT_TOKEN", true);
        Mockito.when(createUser.create(Mockito.any())).thenReturn(response);

        String body = """
        {
          "name":"Juan Rodriguez",
          "email":"juan@rodriguez.org",
          "password":"Abcdef1!",
          "phones":[{"number":"1234567","citycode":"1","contrycode":"57"}]
        }""";

        mvc.perform(post("/api/v1/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(body))
           .andExpect(status().isCreated())
           .andExpect(content().contentType(MediaType.APPLICATION_JSON))
           .andExpect(jsonPath("$.id").value(id.toString()))
           .andExpect(jsonPath("$.name").value("Juan Rodriguez"))
           .andExpect(jsonPath("$.email").value("juan@rodriguez.org"))
           .andExpect(jsonPath("$.token").value("JWT_TOKEN"))
           .andExpect(jsonPath("$.isactive").value(true));
    }

    @Test
    @DisplayName("400 cuando falta name")
    void badRequestWhenNameMissing() throws Exception {
        String body = """
        {
          "email":"juan@rodriguez.org",
          "password":"Abcdef1!",
          "phones":[{"number":"1234567","citycode":"1","contrycode":"57"}]
        }""";

        mvc.perform(post("/api/v1/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(body))
           .andExpect(status().isBadRequest())
           .andExpect(content().contentType(MediaType.APPLICATION_JSON))
           .andExpect(jsonPath("$.mensaje", containsString("obligatorio")));
    }

    @Test
    @DisplayName("400 cuando email no cumple regex")
    void badRequestWhenEmailInvalid() throws Exception {
        String body = """
        {
          "name":"Juan",
          "email":"correo.invalido",
          "password":"Abcdef1!",
          "phones":[{"number":"1234567","citycode":"1","contrycode":"57"}]
        }""";

        mvc.perform(post("/api/v1/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(body))
           .andExpect(status().isBadRequest())
           .andExpect(jsonPath("$.mensaje", containsString("no es válido")));
    }

    @Test
    @DisplayName("400 cuando password no cumple política")
    void badRequestWhenPasswordInvalid() throws Exception {
        String body = """
        {
          "name":"Juan",
          "email":"juan@rodriguez.org",
          "password":"abcdef12",
          "phones":[{"number":"1234567","citycode":"1","contrycode":"57"}]
        }""";

        mvc.perform(post("/api/v1/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(body))
           .andExpect(status().isBadRequest())
           .andExpect(jsonPath("$.mensaje", containsString("no cumple")));
    }

    @Test
    @DisplayName("400 cuando phones está vacío")
    void badRequestWhenPhonesEmpty() throws Exception {
        String body = """
        {
          "name":"Juan",
          "email":"juan@rodriguez.org",
          "password":"Abcdef1!",
          "phones":[]
        }""";

        mvc.perform(post("/api/v1/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(body))
           .andExpect(status().isBadRequest())
           .andExpect(jsonPath("$.mensaje", containsString("al menos un teléfono")));
    }
}
