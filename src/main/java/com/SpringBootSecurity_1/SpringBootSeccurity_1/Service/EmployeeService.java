package com.SpringBootSecurity_1.SpringBootSeccurity_1.Service;

import com.SpringBootSecurity_1.SpringBootSeccurity_1.DTO.EmployeeRequestDTO;
import com.SpringBootSecurity_1.SpringBootSeccurity_1.DTO.EmployeeResponseDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface EmployeeService {

    EmployeeResponseDTO createNewEmployee(EmployeeRequestDTO requestDTO);
EmployeeResponseDTO getEmployeeById(Long id);
List<EmployeeResponseDTO> getAllEmployee();
EmployeeResponseDTO updateEmployee(Long id, EmployeeRequestDTO requestDTO);
void deleteEmployee(Long id);

}

