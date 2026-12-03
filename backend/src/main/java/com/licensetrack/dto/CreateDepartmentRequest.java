package com.licensetrack.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record CreateDepartmentRequest(

        @NotBlank @Size(max=100)
        String name,

        @NotBlank @Size(max=100)
        String costCenter,

        @NotNull @PositiveOrZero @Digits(integer = 8, fraction = 2)
        BigDecimal monthlyBudget
) {}
