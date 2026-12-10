package com.licensetrack.dto;

import com.licensetrack.entity.BillingCycle;
import com.licensetrack.entity.SoftwareLicense;

import java.math.BigDecimal;
import java.time.Instant;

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
    public static SoftwareLicenseResponse from(SoftwareLicense license) {
        return new SoftwareLicenseResponse(
                license.getId(),
                license.getDepartment().getId(),
                license.getVendorName(),
                license.getProductName(),
                license.getCreatedOn(),
                license.getRenewalDate(),
                license.getDaysNotice(),
                license.getBillingCycle(),
                license.getNumberOfSeats(),
                license.getCostPerSeat()
        );
    }
}
