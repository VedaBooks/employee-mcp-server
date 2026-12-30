package com.example.employeemcp.api;

import com.example.employeemcp.api.dto.EmployeeRequest;
import com.example.employeemcp.entity.Employee;
import com.example.employeemcp.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
@Tag(name = "Employees", description = "Employee management operations")
public class EmployeeController {
    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create an employee")
    public Employee create(@Valid @RequestBody EmployeeRequest request) {
        return service.create(request.name(), request.email(), request.department(), request.salary());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get an employee by ID")
    @ApiResponses(@ApiResponse(responseCode = "404", description = "Employee not found"))
    public Employee getById(
            @Parameter(description = "Numeric employee ID") @PathVariable("id") Long id) {
        return service.getById(id);
    }

    @GetMapping
    @Operation(summary = "List all employees")
    public List<Employee> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an employee")
    @ApiResponses(@ApiResponse(responseCode = "404", description = "Employee not found"))
    public Employee update(
            @Parameter(description = "Numeric employee ID") @PathVariable("id") Long id,
            @Valid @RequestBody EmployeeRequest request) {
        return service.update(id, request.name(), request.email(), request.department(), request.salary());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete an employee")
    @ApiResponses(@ApiResponse(responseCode = "404", description = "Employee not found"))
    public void delete(@Parameter(description = "Numeric employee ID") @PathVariable("id") Long id) {
        service.delete(id);
    }

    @GetMapping("/search/department")
    @Operation(summary = "Find employees by department")
    public List<Employee> findByDepartment(
            @Parameter(description = "Department name") @RequestParam("department") @NotBlank String department) {
        return service.byDepartment(department);
    }

    @GetMapping("/search/salary")
    @Operation(summary = "Find employees at or above a salary")
    public List<Employee> findByMinimumSalary(
            @Parameter(description = "Minimum salary")
            @RequestParam("minimumSalary") @DecimalMin("0.0") BigDecimal minimumSalary) {
        return service.salaryAtLeast(minimumSalary);
    }
}
