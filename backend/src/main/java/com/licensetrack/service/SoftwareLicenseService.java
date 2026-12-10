package com.licensetrack.service;

import com.licensetrack.dto.SoftwareLicenseRequest;
import com.licensetrack.entity.Department;
import com.licensetrack.entity.SoftwareLicense;
import com.licensetrack.exception.ConflictException;
import com.licensetrack.exception.ResourceNotFoundException;
import com.licensetrack.repository.DepartmentRepository;
import com.licensetrack.repository.LicenseAssignmentRepository;
import com.licensetrack.repository.SoftwareLicenseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class SoftwareLicenseService {

    private final SoftwareLicenseRepository licenseRepository;
    private final DepartmentRepository departmentRepository;
    private final LicenseAssignmentRepository assignmentRepository;

    public SoftwareLicenseService(
            SoftwareLicenseRepository softwareLicenseRepository,
            DepartmentRepository departmentRepository,
            LicenseAssignmentRepository assignmentRepository) {
        this.licenseRepository = softwareLicenseRepository;
        this.departmentRepository = departmentRepository;
        this.assignmentRepository = assignmentRepository;
    }

    public SoftwareLicense getById(Long id) {
        return licenseRepository.findByIdWithDepartment(id).orElseThrow(
                () -> new ResourceNotFoundException("Software License with ID: "+id+" not found." ));
    }

    public List<SoftwareLicense> getAll() {
        return licenseRepository.findAllWithDepartment();
    }

    public List<SoftwareLicense> findByDepartmentId(Long departmentId) {
        return licenseRepository.findByDepartmentIdWithDepartment(departmentId);
    }

    public List<SoftwareLicense> findByVendorName(String vendorName) {
        return licenseRepository.findAllByVendorNameIgnoreCaseWithDepartment(vendorName);
    }

    @Transactional
    public SoftwareLicense create(SoftwareLicenseRequest request) {
        Department department = departmentRepository.findById(request.departmentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department with ID: " + request.departmentId() + " not found"
                ));

        if (licenseRepository.existsByProductNameIgnoreCaseAndDepartmentId(request.productName(), request.departmentId())) {
            throw new ConflictException("This department already has the license for "+request.productName()+".");
        }
        SoftwareLicense license = new SoftwareLicense(
                department,
                request.vendorName(),
                request.productName(),
                request.numberOfSeats(),
                request.costPerSeat(),
                request.billingCycle(),
                request.renewalDate(),
                request.daysNotice()
                );
        return licenseRepository.save(license);
    }

    @Transactional
    public SoftwareLicense update(Long id, SoftwareLicenseRequest request) {
        SoftwareLicense license = getById(id);
        Department department = departmentRepository.findById(request.departmentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department with ID: " + request.departmentId() + " not found."
                ));
        if (licenseRepository.existsByProductNameIgnoreCaseAndDepartmentIdAndIdNot(request.productName(), request.departmentId(), id)) {
            throw new ConflictException("There is another license with the same name.");
        }
        long assignedSeats = assignmentRepository.countByLicenseIdAndRevokedOnIsNull(id);
        if (request.numberOfSeats() < assignedSeats) {
            throw new ConflictException(
                    "Cannot reduce seats to " + request.numberOfSeats()
                            + " because " + assignedSeats + " seats are currently assigned."
            );
        }

        license.setDepartment(department);
        license.setProductName(request.productName());
        license.setVendorName(request.vendorName());
        license.setNumberOfSeats(request.numberOfSeats());
        license.setCostPerSeat(request.costPerSeat());
        license.setBillingCycle(request.billingCycle());
        license.setRenewalDate(request.renewalDate());
        license.setDaysNotice(request.daysNotice());
        return licenseRepository.save(license);
    }

    @Transactional
    public void delete(Long id) {
        if (!licenseRepository.existsById(id)) {
            throw new ResourceNotFoundException("License does not exist.");
        }
        if (assignmentRepository.existsByLicenseId(id)) {
            throw new ConflictException("This license still has active assignments.");
        }
        licenseRepository.deleteById(id);
    }
}
