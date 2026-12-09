package com.licensetrack.dto;

import com.licensetrack.entity.Department;

import java.math.BigDecimal;

public record DepartmentResponse(
        Long id,
        String name,
        String costCenter,
        BigDecimal monthlyBudget
) {
    public static DepartmentResponse from(Department department) {
        return new DepartmentResponse(
                department.getId(),
                department.getName(),
                department.getCostCenter(),
                department.getMonthlyBudget()
        );
    }
}
