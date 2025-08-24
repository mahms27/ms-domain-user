package com.nisum.msdomainuser.application.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = PhonesMinValidator.class)
@Target({ ElementType.FIELD, ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
public @interface PhonesMin {
  int min() default 1;
  String message() default "Debe registrar al menos un teléfono";
  Class<?>[] groups() default {};
  Class<? extends Payload>[] payload() default {};
}