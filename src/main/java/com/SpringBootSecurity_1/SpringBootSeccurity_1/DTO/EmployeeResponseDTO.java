package com.SpringBootSecurity_1.SpringBootSeccurity_1.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeResponseDTO {

    private Long empId;
    private String empName;
    private String empEmail;
    private String empPhone;
    private String empGender;
    private String empRole;
}

