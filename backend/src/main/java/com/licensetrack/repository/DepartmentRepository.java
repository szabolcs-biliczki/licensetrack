package com.licensetrack.repository;

import com.licensetrack.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

    boolean existsByCostCenterIgnoreCase(String costCenter);

    boolean existsByNameIgnoreCase(String name);

    boolean existsByNameAndIdNot(String name, Long id); // excludes id you pass in

    boolean existsByCostCenterIgnoreCaseAndIdNot(String costCenter, Long id);

    List<Department> findAllByOrderByNameAsc();
}
