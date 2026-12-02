package com.licensetrack.backend.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "departments")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @Column(name = "cost_center", nullable = false, unique = true, length = 50)
    private String costCenter;

    @Column(name = "monthly_budget", nullable = false, precision = 10, scale = 2)
    private BigDecimal monthlyBudget;

    protected Department() {}

    public Department(String name, String costCenter, BigDecimal monthlyBudget) {
        this.name = name;
        this.costCenter = costCenter;
        this.monthlyBudget = monthlyBudget;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public BigDecimal getMonthlyBudget() {
        return monthlyBudget;
    }

    public void setMonthlyBudget(BigDecimal monthlyBudget) {
        this.monthlyBudget = monthlyBudget;
    }
}
