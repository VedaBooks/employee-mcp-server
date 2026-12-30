package com.example.employeemcp.service;

import com.example.employeemcp.entity.Employee;
import com.example.employeemcp.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class EmployeeService {
    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public Employee create(String name, String email, String department, BigDecimal salary) {
        return repository.save(new Employee(name, email, department, salary));
    }

    @Transactional(readOnly = true)
    public Employee getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));
    }

    @Transactional(readOnly = true)
    public List<Employee> getAll() {
        return repository.findAll();
    }

    public Employee update(Long id, String name, String email, String department, BigDecimal salary) {
        Employee employee = getById(id);
        employee.setName(name);
        employee.setEmail(email);
        employee.setDepartment(department);
        employee.setSalary(salary);
        return repository.save(employee);
    }

    public String delete(Long id) {
        Employee employee = getById(id);
        repository.delete(employee);
        return "Deleted employee " + id;
    }

    @Transactional(readOnly = true)
    public List<Employee> byDepartment(String department) {
        return repository.findByDepartmentIgnoreCase(department);
    }

    @Transactional(readOnly = true)
    public List<Employee> salaryAtLeast(BigDecimal minimumSalary) {
        return repository.findBySalaryGreaterThanEqualOrderBySalaryDesc(minimumSalary);
    }
}
