package com.ProjectTest.ApplicantManagementBE.service;

import com.ProjectTest.ApplicantManagementBE.entity.Applicant;
import com.ProjectTest.ApplicantManagementBE.exception.ResourceNotFoundException;
import com.ProjectTest.ApplicantManagementBE.repository.ApplicantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ApplicantService {

    private final ApplicantRepository applicantRepository;

    @Transactional(readOnly = true)
    public List<Applicant> getAllApplicants() {
        return applicantRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Applicant getApplicantById(Integer id) {
        return applicantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Applicant", "id", id));
    }

    @Transactional
    public Applicant createApplicant(Applicant applicant) {
        return applicantRepository.save(applicant);
    }

    @Transactional
    public Applicant updateApplicant(Integer id, Applicant applicantDetails) {
        Applicant applicant = getApplicantById(id);
        
        applicant.setFirstName(applicantDetails.getFirstName());
        applicant.setLastName(applicantDetails.getLastName());
        applicant.setEmail(applicantDetails.getEmail());
        applicant.setPhone(applicantDetails.getPhone());
        applicant.setResume(applicantDetails.getResume());
        applicant.setDateApplied(applicantDetails.getDateApplied());
        applicant.setStatus(applicantDetails.getStatus());
        
        return applicantRepository.save(applicant);
    }

    @Transactional
    public void deleteApplicant(Integer id) {
        Applicant applicant = getApplicantById(id);
        applicantRepository.delete(applicant);
    }
}
