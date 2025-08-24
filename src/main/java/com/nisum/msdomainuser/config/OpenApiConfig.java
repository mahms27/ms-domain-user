package com.nisum.msdomainuser.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI api() {
        return new OpenAPI().info(new Info()
                .title("ms-domain-user API")
                .version("v1")
                .description("Ejercicio técnico Java - Nisum Latam")
                .contact(new Contact()
                        .name("Desarrollado por: Miguel Hernández   ")
                        .email("miguel.hernandez27@gmail.com")
                        .url("tel:+573188253258")
                ));
    }
}
