
package com.nisum.msdomainuser.application.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = ValidPasswordValidator.class)
@Target({ ElementType.FIELD, ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidPassword {
  String message() default "Password con formato inválido";
  Class<?>[] groups() default {};
  Class<? extends Payload>[] payload() default {};
}
