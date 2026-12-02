package com.licensetrack.backend.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "license_assignments")
public class LicenseAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "license_id", nullable = false)
    private SoftwareLicense license;

    @Column(name = "employee_name", nullable = false, length = 120)
    private String employeeName;

    @Column(name = "employee_email", nullable = false, length = 150)
    private String employeeEmail;

    @Column(name = "assigned_on", nullable = false, updatable = false)
    private LocalDate assignedOn = LocalDate.now();

    @Column(name = "revoked_on")
    private LocalDate revokedOn;

    protected LicenseAssignment() {}

    public LicenseAssignment(SoftwareLicense license, String employeeName, String employeeEmail) {
        this.license = license;
        this.employeeName = employeeName;
        this.employeeEmail = employeeEmail;
    }

    public boolean isActive() {
        return revokedOn == null;
    }

    public void revoke() {
        this.revokedOn = LocalDate.now();
    }

    public Long getId() {
        return id;
    }

    public SoftwareLicense getLicense() {
        return license;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getEmployeeEmail() {
        return employeeEmail;
    }

    public LocalDate getAssignedOn() {
        return assignedOn;
    }

    public LocalDate getRevokedOn() {
        return revokedOn;
    }
}