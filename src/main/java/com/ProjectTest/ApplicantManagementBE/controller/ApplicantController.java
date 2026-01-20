package com.ProjectTest.ApplicantManagementBE.controller;

import com.ProjectTest.ApplicantManagementBE.entity.Applicant;
import com.ProjectTest.ApplicantManagementBE.service.ApplicantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/applicants")
@RequiredArgsConstructor
public class ApplicantController {

    private final ApplicantService applicantService;

    // Get all applicants
    @GetMapping
    public ResponseEntity<List<Applicant>> getAllApplicants() {
        List<Applicant> applicants = applicantService.getAllApplicants();
        return ResponseEntity.ok(applicants);
    }

    // Get applicant by ID
    @GetMapping("/{id}")
    public ResponseEntity<Applicant> getApplicantById(@PathVariable Integer id) {
        Applicant applicant = applicantService.getApplicantById(id);
        return ResponseEntity.ok(applicant);
    }

    // Create new applicant
    @PostMapping
    public ResponseEntity<Applicant> createApplicant(@Valid @RequestBody Applicant applicant) {
        Applicant createdApplicant = applicantService.createApplicant(applicant);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdApplicant);
    }

    // Update existing applicant
    @PutMapping("/{id}")
    public ResponseEntity<Applicant> updateApplicant(
            @PathVariable Integer id,
            @Valid @RequestBody Applicant applicantDetails) {
        Applicant updatedApplicant = applicantService.updateApplicant(id, applicantDetails);
        return ResponseEntity.ok(updatedApplicant);
    }

    // Delete applicant
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Boolean>> deleteApplicant(@PathVariable Integer id) {
        applicantService.deleteApplicant(id);
        Map<String, Boolean> response = new HashMap<>();
        response.put("deleted", Boolean.TRUE);
        return ResponseEntity.ok(response);
    }
}
