package com.licensetrack.dto;

import com.licensetrack.entity.BillingCycle;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CreateSoftwareLicenseRequest(

        @NotNull
        Long departmentId,

        @NotBlank @Size(max=100)
        String vendorName,

        @NotBlank @Size(max=100)
        String productName,

        @NotNull
        LocalDate renewalDate,

        @NotNull @PositiveOrZero
        Integer daysNotice,

        @NotNull
        BillingCycle billingCycle,

        @NotNull @Positive
        Integer numberOfSeats,

        @NotNull @PositiveOrZero @Digits(integer = 8, fraction = 2)
        BigDecimal costPerSeat
) {
}
