package com.SpringBootSecurity_1.SpringBootSeccurity_1.ServiceImpl;

import com.SpringBootSecurity_1.SpringBootSeccurity_1.DTO.EmployeeRequestDTO;
import com.SpringBootSecurity_1.SpringBootSeccurity_1.DTO.EmployeeResponseDTO;
import com.SpringBootSecurity_1.SpringBootSeccurity_1.Entity.Employee;
import com.SpringBootSecurity_1.SpringBootSeccurity_1.Repository.EmployeeRepository;
import com.SpringBootSecurity_1.SpringBootSeccurity_1.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    @Override
    public EmployeeResponseDTO createNewEmployee(EmployeeRequestDTO requestDTO) {

        Employee newEmployee = new Employee();

        newEmployee.setEmpName(requestDTO.getEmpName());
        newEmployee.setEmpEmail(requestDTO.getEmpEmail());
        newEmployee.setEmpPhone(requestDTO.getEmpPhone());
        newEmployee.setEmpGender(requestDTO.getEmpGender());
        newEmployee.setEmpRole(requestDTO.getEmpRole());

        newEmployee.setEmpPassword(passwordEncoder.encode(requestDTO.getEmpPassword()));

        Employee savedEmployee = employeeRepository.save(newEmployee);

        return new EmployeeResponseDTO(
                savedEmployee.getEmpId(),
                savedEmployee.getEmpName(),
                savedEmployee.getEmpEmail(),
                savedEmployee.getEmpPhone(),
                savedEmployee.getEmpGender(),
                savedEmployee.getEmpRole()
        );
    }

    @Override
    public EmployeeResponseDTO getEmployeeById(Long id) {

        Employee employee = employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found...!!"));
        return new EmployeeResponseDTO(
                employee.getEmpId(),
                employee.getEmpName(),
                employee.getEmpEmail(),
                employee.getEmpPhone(),
                employee.getEmpGender(),
                employee.getEmpRole());

    }

    @Override
    public List<EmployeeResponseDTO> getAllEmployee() {
        List<Employee> getAll = employeeRepository.findAll();
        return getAll.stream().map(employee -> new EmployeeResponseDTO(
                employee.getEmpId(),
                employee.getEmpName(),
                employee.getEmpEmail(),
                employee.getEmpPhone(),
                employee.getEmpGender(),
                employee.getEmpRole()
        )).toList();


    }

    @Override
    public EmployeeResponseDTO updateEmployee(Long id, EmployeeRequestDTO requestDTO) {
        Employee employee = employeeRepository.findById(id).orElse(null);
        if (employee == null) {
            return null;
        }
        employee.setEmpName(requestDTO.getEmpName());
        employee.setEmpEmail(requestDTO.getEmpEmail());
        employee.setEmpPhone(requestDTO.getEmpPhone());
        employee.setEmpPassword(passwordEncoder.encode(requestDTO.getEmpPassword()));
        employee.setEmpGender(requestDTO.getEmpGender());
        employee.setEmpRole(requestDTO.getEmpRole());

        Employee updatedEmployee = employeeRepository.save(employee);
        return new EmployeeResponseDTO(
                updatedEmployee.getEmpId(),
                updatedEmployee.getEmpName(),
                updatedEmployee.getEmpEmail(),
                updatedEmployee.getEmpPhone(),
                updatedEmployee.getEmpGender(),
                updatedEmployee.getEmpRole()
        );

    }

    @Override
    public void deleteEmployee(Long id) {
        if (!employeeRepository.existsById(id)) {
            throw new RuntimeException("Employee not found...!!!");

        }
        employeeRepository.deleteById(id);
    }
}






