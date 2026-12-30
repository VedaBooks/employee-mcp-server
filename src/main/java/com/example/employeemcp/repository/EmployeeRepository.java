package com.example.employeemcp.repository;

import com.example.employeemcp.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import java.math.BigDecimal;
import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<Employee> findByDepartmentIgnoreCase(String department);
    List<Employee> findBySalaryGreaterThanEqualOrderBySalaryDesc(BigDecimal salary);
}
