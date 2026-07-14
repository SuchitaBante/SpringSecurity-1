package com.SpringBootSecurity_1.SpringBootSeccurity_1.Repository;

import com.SpringBootSecurity_1.SpringBootSeccurity_1.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long> {

    Optional<Employee> findByEmpEmail(String empEmail);
}
