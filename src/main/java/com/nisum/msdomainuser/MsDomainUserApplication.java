
package com.nisum.msdomainuser;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import com.nisum.msdomainuser.config.ValidationProperties;

@SpringBootApplication
@EnableConfigurationProperties(ValidationProperties.class)
public class MsDomainUserApplication {
    public static void main(String[] args) {
        SpringApplication.run(MsDomainUserApplication.class, args);
    }
}
