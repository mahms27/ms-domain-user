
package com.nisum.msdomainuser.application.validation;

import java.lang.annotation.*;

@Documented
@jakarta.validation.Constraint(validatedBy = ValidEmailValidator.class)
@Target({ ElementType.FIELD, ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidEmail {
  String message() default "Email con formato inválido";
  Class<?>[] groups() default {};
  Class<? extends jakarta.validation.Payload>[] payload() default {};
}

