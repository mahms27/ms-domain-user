
package com.nisum.msdomainuser.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "validation")
public class ValidationProperties {
    private String emailRegex;
    private String passwordRegex;

    public String getEmailRegex() {
        return emailRegex;
    }
    public void setEmailRegex(String emailRegex) {
        this.emailRegex = emailRegex;
    }
    public String getPasswordRegex() {
        return passwordRegex;
    }
    public void setPasswordRegex(String passwordRegex) {
        this.passwordRegex = passwordRegex;
    }
}
