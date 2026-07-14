package com.SpringBootSecurity_1.SpringBootSeccurity_1.Controller;

import com.SpringBootSecurity_1.SpringBootSeccurity_1.DTO.EmployeeRequestDTO;
import com.SpringBootSecurity_1.SpringBootSeccurity_1.DTO.EmployeeResponseDTO;
import com.SpringBootSecurity_1.SpringBootSeccurity_1.Entity.ResponseAPI;
import com.SpringBootSecurity_1.SpringBootSeccurity_1.Service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/add")
    public ResponseEntity<ResponseAPI<EmployeeResponseDTO>> registerEmployee(
            @Valid @RequestBody EmployeeRequestDTO employee) {

        EmployeeResponseDTO newEmployee = employeeService.createNewEmployee(employee);
        ResponseAPI<EmployeeResponseDTO> response =
                new ResponseAPI<>("Employee created successfully..", newEmployee);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/all")
    public ResponseEntity<List<EmployeeResponseDTO>> getAllEmployee() {
        List<EmployeeResponseDTO> getAll = employeeService.getAllEmployee();
        return ResponseEntity.ok(getAll);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<EmployeeResponseDTO> getEmployeeById(@PathVariable Long id) {
        EmployeeResponseDTO getEmployee = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(getEmployee);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<EmployeeResponseDTO> updateEmployee(
            @PathVariable Long id,
            @RequestBody EmployeeRequestDTO requestDTO) {

        EmployeeResponseDTO updatedEmployee = employeeService.updateEmployee(id, requestDTO);
        return ResponseEntity.ok(updatedEmployee);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteEmployeeById(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok("Employee Deleted Successfully...!!!");
    }
}