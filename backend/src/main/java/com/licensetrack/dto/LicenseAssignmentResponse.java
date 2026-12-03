package com.licensetrack.dto;

import java.time.LocalDate;

public record LicenseAssignmentResponse(
        Long id,
        Long licenseId,
        String employeeName,
        String employeeEmail,
        LocalDate assignedOn,
        LocalDate revokedOn
) {
}
