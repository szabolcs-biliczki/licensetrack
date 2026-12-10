package com.licensetrack.repository;

import com.licensetrack.entity.SoftwareLicense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SoftwareLicenseRepository extends JpaRepository<SoftwareLicense, Long> {

    // REMOVED existsByProductName(String productName)
    // SQL schema does NOT have a UNIQUE constraint on product_name (multiple departments)
    // can own separate licenses for the same product (e.g., two Slack workspaces).

    boolean existsByDepartmentId(Long departmentId);

    boolean existsByProductNameIgnoreCaseAndDepartmentId(String name, Long departmentId);

    boolean existsByProductNameIgnoreCaseAndDepartmentIdAndIdNot(String name, Long departmentId, Long id);
    // "AndIdNot" <==> "and with a different id"

    @Query("SELECT l FROM SoftwareLicense l JOIN FETCH l.department ORDER BY l.renewalDate ASC")
    List<SoftwareLicense> findAllWithDepartment();

    @Query("SELECT l FROM SoftwareLicense l JOIN FETCH l.department WHERE l.id = :id")
    Optional<SoftwareLicense> findByIdWithDepartment(@Param("id") Long id);

    @Query("SELECT l FROM SoftwareLicense l JOIN FETCH l.department WHERE l.department.id = :departmentId ORDER BY l.renewalDate ASC")
    List<SoftwareLicense> findByDepartmentIdWithDepartment(@Param("departmentId") Long departmentId);

    @Query("SELECT l FROM SoftwareLicense l JOIN FETCH l.department WHERE LOWER(l.vendorName) = LOWER(:vendorName) ORDER BY l.renewalDate ASC")
    List<SoftwareLicense> findAllByVendorNameIgnoreCaseWithDepartment(@Param("vendorName") String vendorName);

    // Useful for a "renewing soon" alert endpoint
    @Query("SELECT l FROM SoftwareLicense l JOIN FETCH l.department WHERE l.renewalDate <= :cutoffDate ORDER BY l.renewalDate ASC")
    List<SoftwareLicense> findAllRenewingBefore(@Param("cutoffDate") LocalDate cutoffDate);
}