package com.licensetrack.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record CreateLicenseAssignmentRequest(

        @NotNull
        Long licenseId,

        @NotBlank @Size(max=100)
        String employeeName,

        @NotBlank @Email @Size(max=100)
        String employeeEmail,

        @NotNull
        LocalDate assignedOn,

        LocalDate revokedOn
) {
}
