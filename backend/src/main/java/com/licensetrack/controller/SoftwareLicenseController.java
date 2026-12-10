package com.licensetrack.controller;

import com.licensetrack.dto.SoftwareLicenseRequest;
import com.licensetrack.dto.SoftwareLicenseResponse;
import com.licensetrack.entity.SoftwareLicense;
import com.licensetrack.service.SoftwareLicenseService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/licenses")
public class SoftwareLicenseController {
    private final SoftwareLicenseService licenseService;

    public SoftwareLicenseController(SoftwareLicenseService licenseService) {
        this.licenseService = licenseService;
    }

    @GetMapping
    public List<SoftwareLicenseResponse> findAll() {
        List<SoftwareLicenseResponse> result = new ArrayList<>();
        for (SoftwareLicense license : licenseService.getAll()) {
            result.add(SoftwareLicenseResponse.from(license));
        }
        return result;
    }

    @GetMapping("/{id}")
    public SoftwareLicenseResponse getById(@PathVariable Long id) {
        return SoftwareLicenseResponse.from(licenseService.getById(id));
    }

    @GetMapping("/{departmentId}")
    public List<SoftwareLicenseResponse> getByDepartmentId(@PathVariable Long id) {
        List<SoftwareLicenseResponse> result = new ArrayList<>();
        for (SoftwareLicense license : licenseService.findByDepartmentId(id)) {
            result.add(SoftwareLicenseResponse.from(license));
        }
        return result;
    }

    @GetMapping
    public List<SoftwareLicenseResponse> getByVendorName(@Valid String vendorName) {
        List<SoftwareLicenseResponse> result = new ArrayList<>();
        for (SoftwareLicense license : licenseService.findByVendorName(vendorName)) {
            result.add(SoftwareLicenseResponse.from(license));
        }
        return result;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SoftwareLicenseResponse create(@Valid @RequestBody SoftwareLicenseRequest request) {
        return SoftwareLicenseResponse.from(licenseService.create(request));
    }

    @PutMapping("/{id}")
    public SoftwareLicenseResponse update(@PathVariable Long id, @Valid @RequestBody SoftwareLicenseRequest request) {
        return SoftwareLicenseResponse.from(licenseService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        licenseService.delete(id);
    }
}
