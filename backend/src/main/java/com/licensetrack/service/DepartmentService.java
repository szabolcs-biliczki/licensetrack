package com.licensetrack.service;

import com.licensetrack.dto.DepartmentRequest;
import com.licensetrack.entity.Department;
import com.licensetrack.exception.ConflictException;
import com.licensetrack.exception.ResourceNotFoundException;
import com.licensetrack.repository.DepartmentRepository;
import com.licensetrack.repository.SoftwareLicenseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final SoftwareLicenseRepository licenseRepository;

    public DepartmentService(DepartmentRepository departmentRepository, SoftwareLicenseRepository licenseRepository) {
        this.departmentRepository = departmentRepository;
        this.licenseRepository = licenseRepository;
    }

    public Department getById(Long id) {
        return departmentRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Department with ID: "+id+" not found.")
        );
    }

    public List<Department> getAll() {
        return departmentRepository.findAllByOrderByNameAsc();
    }

    @Transactional
    public Department create(DepartmentRequest request) {
        if (departmentRepository.existsByNameIgnoreCase(request.name())) {
            throw new ConflictException("Department with name '" + request.name() + "' already exists");
        }
        if (departmentRepository.existsByCostCenterIgnoreCase(request.costCenter())) {
            throw new ConflictException("Department with cost center '" + request.costCenter() + "' already exists");
        }
        Department department = new Department(request.name(), request.costCenter(), request.monthlyBudget());
        return departmentRepository.save(department);
    }

    @Transactional
    public Department update(Long id, DepartmentRequest request) {
        Department department = getById(id);
        if (departmentRepository.existsByNameAndIdNot(request.name(), id)) {
            throw new ConflictException("Department with name "+ request.name() +" already exists.");
        }
        if(departmentRepository.existsByCostCenterIgnoreCaseAndIdNot(request.costCenter(), id)) {
            throw new ConflictException("Cost center " + request.costCenter() +" belongs to another department.");
        }
        department.setName(request.name());
        department.setCostCenter(request.costCenter());
        department.setMonthlyBudget(request.monthlyBudget());
        return departmentRepository.save(department);
    }

    @Transactional
    public void delete(Long id) {
        if (!departmentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Department does not exist.");
        }
        if (licenseRepository.existsByDepartmentId(id)) {
            throw new ConflictException("Cannot delete department with ID " + id + " because it still has assigned licenses");
        }
        departmentRepository.deleteById(id);
    }
}
