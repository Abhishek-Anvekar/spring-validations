package com.javaguides.employee_service.validations;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target({ElementType.FIELD,ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Constraint(validatedBy = DepartmentCodeValidator.class)
public @interface DepartmentCodeValid {

    //error message
    //If you’re manually building constraint violations (as you are), the message() defined in the annotation is ignored and not used during validation.
    //If you don’t manually build a message: the default message from the annotation is used.
    //If you do build messages manually (as you are now - check in DepartmentCodeValidator class): only your custom template messages will be shown — not the annotation default.
    String message() default "Department Code is not Valid !!"; // so this message will be ignored. in our case custom template messages will be shown.

    //Represent group of constraints
    Class<?>[] groups() default { };

    // additional information of Annotation
    Class<? extends Payload>[] payload() default { };
}
