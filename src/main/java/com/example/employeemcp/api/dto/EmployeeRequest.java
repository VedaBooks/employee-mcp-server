package com.example.employeemcp.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

@Schema(description = "Employee data used when creating or updating an employee")
public record EmployeeRequest(
        @Schema(description = "Employee full name", example = "Asha Patel")
        @NotBlank String name,
        @Schema(description = "Unique employee email", example = "asha@example.com")
        @Email String email,
        @Schema(description = "Department", example = "IT")
        @NotBlank String department,
        @Schema(description = "Annual or monthly salary amount", example = "65000.00")
        @NotNull @DecimalMin("0.0") BigDecimal salary) {
}
