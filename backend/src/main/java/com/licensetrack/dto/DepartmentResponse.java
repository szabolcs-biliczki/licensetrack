package com.licensetrack.dto;

import java.math.BigDecimal;

public record DepartmentResponse(
        Long id,
        String name,
        String costCenter,
        BigDecimal monthlyBudget
) {}
