package com.SpringBootSecurity_1.SpringBootSeccurity_1.Config;

import com.SpringBootSecurity_1.SpringBootSeccurity_1.Entity.Employee;
import com.SpringBootSecurity_1.SpringBootSeccurity_1.Repository.EmployeeRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomEmployeeDetailsConfig implements UserDetailsService {

    private final EmployeeRepository employeeRepository;

    public CustomEmployeeDetailsConfig(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Employee employee = employeeRepository.findByEmpEmail(username).orElseThrow(() -> new RuntimeException("Employee not found..!"));
        return org.springframework.security.core.userdetails.User.builder()
                .username(employee.getEmpName())
                .password(employee.getEmpPassword())
                .roles(employee.getEmpRole())
                .build();
    }
}



