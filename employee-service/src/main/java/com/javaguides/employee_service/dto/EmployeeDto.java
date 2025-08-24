package com.javaguides.employee_service.dto;

import com.javaguides.employee_service.validations.DepartmentCodeValid;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDto {

    private long id;
    @Size(min = 3,max = 20, message = "Invalid first name !! Name length should be in between 3 to 20")
    private String firstName;
    @Size(min = 3,max = 20, message = "Invalid last name !! Last Name length should be in between 3 to 20")
    private String lastName;
    @Pattern(regexp = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$",message = "Invalid user Email !!")
    @NotBlank(message = "Email is required !!")
    private String email;
    @DepartmentCodeValid //Custom Validation Annotation
    private String departmentCode;
}
