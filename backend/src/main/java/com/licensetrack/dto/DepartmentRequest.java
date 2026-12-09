package com.licensetrack.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record DepartmentRequest(

        @NotBlank @Size(max=100)
        String name,

        @NotBlank @Size(max=50)
        String costCenter,

        @NotNull @PositiveOrZero @Digits(integer = 8, fraction = 2)
        BigDecimal monthlyBudget
) {
        public DepartmentRequest {
                name = name != null ? name.trim() : null;
                costCenter = costCenter != null ? costCenter.trim() : null;
        }
}
