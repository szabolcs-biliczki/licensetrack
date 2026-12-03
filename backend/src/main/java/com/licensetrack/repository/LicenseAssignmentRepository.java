package com.licensetrack.repository;

import com.licensetrack.entity.LicenseAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface LicenseAssignmentRepository extends JpaRepository<LicenseAssignment, Long> {

    boolean existsByLicenseId(Long licenseId);

    boolean existsByLicenseIdAndEmployeeEmail(Long licenseId, String email);

    long countByLicenseIdAndRevokedOnIsNull(Long licenseId); // revoked on is null so revoked licenses are not counted

    List<LicenseAssignment> findAllByLicenseIdAndRevokedOnIsNull(Long id);

    @Query("SELECT new com.licensetrack.repository.LicenseSeatCount(l.license.id, COUNT(l)) FROM LicenseAssignment l WHERE l.revokedOn IS NULL GROUP BY l.license.id")
    List<LicenseSeatCount> countActiveSeatsGroupedByLicense();

    List<LicenseAssignment> findByEmployeeEmail(String employeeEmail);
}
