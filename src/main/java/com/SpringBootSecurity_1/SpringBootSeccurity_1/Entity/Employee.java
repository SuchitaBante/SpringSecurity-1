package com.SpringBootSecurity_1.SpringBootSeccurity_1.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long empId;

    @NotBlank(message = "Employee name is required.")
    @Size(min = 3, max = 30, message = "Employee name should be between 3 and 30 characters.")
    private String empName;

    @NotBlank(message = "Employee email is required.")
    @Email(message = "Please enter a valid email address.")
    private String empEmail;

    @NotBlank(message = "Employee password is required.")
    @Size(min = 6, message = "Password must contain at least 6 characters.")
    private String empPassword;

    @NotBlank(message = "Phone number is required.")
    @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be exactly 10 digits.")
    private String empPhone;

    @NotBlank(message = "Employee gender is required.")
    private String empGender;

    @NotBlank(message = "Employee role is required.")
    private String empRole;
}