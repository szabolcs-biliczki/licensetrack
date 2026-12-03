package com.licensetrack.dto;

import com.licensetrack.entity.BillingCycle;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

public record SoftwareLicenseResponse(
        Long id,
        Long departmentId,
        String vendorName,
        String productName,
        Instant createdOn,
        Instant renewalDate,
        Integer daysNotice,
        BillingCycle billingCycle,
        Integer numberOfSeats,
        BigDecimal costPerSeat
) {
}
