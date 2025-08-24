package com.javaguides.employee_service.validations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class DepartmentCodeValidator implements ConstraintValidator<DepartmentCodeValid,String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {

        //custom template messages on constraint violations

        if (value == null || value.isBlank()) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("Department code cannot be null or blank")
                    .addConstraintViolation();
            return false;
        }

//        if (value.length() <= 5) {
//            context.disableDefaultConstraintViolation();
//            context.buildConstraintViolationWithTemplate("Department code must be longer than 5 characters")
//                    .addConstraintViolation();
//            return false;
//        }

        if (!value.matches("^[A-Z]{2,}00[0-1]$")) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("Department code must end with 000 or 001 and start with at least 2 uppercase letters")
                    .addConstraintViolation();
            return false;
        }

        return true;
    }
}
