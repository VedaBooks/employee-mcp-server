package com.example.employeemcp.tools;

import com.example.employeemcp.entity.Employee;
import com.example.employeemcp.service.EmployeeService;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.util.List;

@Component
public class EmployeeMcpTools {
    private final EmployeeService service;

    public EmployeeMcpTools(EmployeeService service) {
        this.service = service;
    }

    @McpTool(name = "create_employee", description = "Create an employee record.")
    public Employee createEmployee(
            @McpToolParam(description = "Employee full name") String name,
            @McpToolParam(description = "Unique employee email") String email,
            @McpToolParam(description = "Department, for example IT or HR") String department,
            @McpToolParam(description = "Annual or monthly salary as a decimal amount") BigDecimal salary) {
        return service.create(name, email, department, salary);
    }

    @McpTool(name = "get_employee", description = "Get one employee by employee ID.")
    public Employee getEmployee(
            @McpToolParam(description = "Numeric employee ID") Long id) {
        return service.getById(id);
    }

    @McpTool(name = "get_all_employees", description = "List all employees.")
    public List<Employee> getAllEmployees() {
        return service.getAll();
    }

    @McpTool(name = "update_employee", description = "Update all fields of an existing employee.")
    public Employee updateEmployee(
            @McpToolParam(description = "Numeric employee ID") Long id,
            @McpToolParam(description = "Employee full name") String name,
            @McpToolParam(description = "Unique employee email") String email,
            @McpToolParam(description = "Department") String department,
            @McpToolParam(description = "Salary as a decimal amount") BigDecimal salary) {
        return service.update(id, name, email, department, salary);
    }

    @McpTool(name = "delete_employee", description = "Permanently delete an employee. Ask for confirmation before calling.")
    public String deleteEmployee(
            @McpToolParam(description = "Numeric employee ID to delete") Long id) {
        return service.delete(id);
    }

    @McpTool(name = "find_by_department", description = "Find employees in a department.")
    public List<Employee> findByDepartment(
            @McpToolParam(description = "Department name, for example Finance") String department) {
        return service.byDepartment(department);
    }

    @McpTool(name = "find_salary_at_least", description = "Find employees whose salary is at least the given amount.")
    public List<Employee> findSalaryAtLeast(
            @McpToolParam(description = "Minimum salary amount") BigDecimal minimumSalary) {
        return service.salaryAtLeast(minimumSalary);
    }
}
