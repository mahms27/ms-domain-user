
package com.nisum.msdomainuser.application.validation;

import com.nisum.msdomainuser.config.ValidationProperties;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.stereotype.Component;

import java.util.regex.Pattern;

@Component
public class ValidPasswordValidator implements ConstraintValidator<ValidPassword, String> {
  private  final ValidationProperties props;

    public ValidPasswordValidator(ValidationProperties props) {
        this.props = props;
    }

    @Override
  public boolean isValid(String value, ConstraintValidatorContext context) {
    if (value == null) return true;
    var regex = props.getPasswordRegex();
    return Pattern.compile(regex).matcher(value).matches();
  }
}
