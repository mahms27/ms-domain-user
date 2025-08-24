package com.nisum.msdomainuser.application.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.List;

public class PhonesMinValidator implements ConstraintValidator<PhonesMin, List<?>> {
  private int min;

  @Override
  public void initialize(PhonesMin constraintAnnotation) {
    this.min = constraintAnnotation.min();
  }

  @Override
  public boolean isValid(List<?> value, ConstraintValidatorContext context) {
    if (value == null) {
      return true;
    }
    return value.size() >= min;
  }
}
