package com.licensetrack.backend.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "software_licenses")
public class SoftwareLicense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;

    @Column(name = "vendor_name", nullable = false, length = 100)
    private String vendorName;

    @Column(name = "product_name", nullable = false, length = 100)
    private String productName;

    @Column(name = "number_of_seats", nullable = false)
    private Integer numberOfSeats;

    @Column(name = "cost_per_seat", nullable = false, precision = 10, scale = 2)
    private BigDecimal costPerSeat;

    @Enumerated(EnumType.STRING)
    @Column(name = "billing_cycle", nullable = false, length = 20)
    private BillingCycle billingCycle;

    @Column(name = "renewal_date", nullable = false)
    private LocalDate renewalDate;

    @Column(name = "days_notice", nullable = false)
    private Integer daysNotice = 30;

    @Column(name = "created_on", nullable = false, updatable = false)
    private Instant createdOn = Instant.now();

    protected SoftwareLicense() {}

    public SoftwareLicense(
            Department department,
            String vendorName,
            String productName,
            Integer numberOfSeats,
            BigDecimal costPerSeat,
            BillingCycle billingCycle,
            LocalDate renewalDate,
            Integer daysNotice
    ) {
        this.department = department;
        this.vendorName = vendorName;
        this.productName = productName;
        this.numberOfSeats = numberOfSeats;
        this.costPerSeat = costPerSeat;
        this.billingCycle = billingCycle;
        this.renewalDate = renewalDate;
        this.daysNotice = daysNotice;
    }

    public Long getId() {
        return id;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public String getVendorName() {
        return vendorName;
    }

    public void setVendorName(String vendorName) {
        this.vendorName = vendorName;

    }
    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Integer getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(Integer totalSeats) {
        this.numberOfSeats = totalSeats;
    }

    public BigDecimal getCostPerSeat() {
        return costPerSeat;
    }

    public void setCostPerSeat(BigDecimal costPerSeat) {
        this.costPerSeat = costPerSeat;
    }

    public BillingCycle getBillingCycle() {
        return billingCycle;
    }

    public void setBillingCycle(BillingCycle billingCycle) {
        this.billingCycle = billingCycle;
    }

    public LocalDate getRenewalDate() {
        return renewalDate;
    }

    public void setRenewalDate(LocalDate renewalDate) {
        this.renewalDate = renewalDate;
    }

    public Integer getDaysNotice() {
        return daysNotice;
    }

    public void setDaysNotice(Integer cancellationNoticeDays) {
        this.daysNotice = cancellationNoticeDays;
    }

    public Instant getCreatedOn() {
        return createdOn;
    }
}