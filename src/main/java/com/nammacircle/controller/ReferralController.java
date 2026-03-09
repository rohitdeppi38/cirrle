package com.nammacircle.controller;

import com.nammacircle.model.Candidate;
import com.nammacircle.model.Company;
import com.nammacircle.model.Referral;
import com.nammacircle.repository.CandidateRepository;
import com.nammacircle.repository.CompanyRepository;
import com.nammacircle.service.ReferralService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/referrals")
public class ReferralController {

    private final ReferralService referralService;
    private final CandidateRepository candidateRepository; // Just for testing setup
    private final CompanyRepository companyRepository;     // Just for testing setup

    public ReferralController(ReferralService referralService, 
                              CandidateRepository candidateRepository, 
                              CompanyRepository companyRepository) {
        this.referralService = referralService;
        this.candidateRepository = candidateRepository;
        this.companyRepository = companyRepository;
    }

    @PostMapping
    public ResponseEntity<?> createReferral(@RequestBody Map<String, Long> payload) {
        Long candidateId = payload.get("candidateId");
        Long companyId = payload.get("companyId");
        
        Referral referral = referralService.referCandidate(candidateId, companyId);
        return new ResponseEntity<>(Map.of(
                "message", "Referral successful",
                "referralId", referral.getId(),
                "candidateName", referral.getCandidate().getName(),
                "companyName", referral.getCompany().getName()
        ), HttpStatus.CREATED);
    }

    // A utility endpoint to setup test data easily
    @PostMapping("/setup")
    public ResponseEntity<?> setupTestData() {
        Candidate c1 = candidateRepository.save(new Candidate("Rohit", "rohit@test.com"));
        Candidate c2 = candidateRepository.save(new Candidate("Alice", "alice@test.com"));
        Company co1 = companyRepository.save(new Company("NammaCircle"));
        Company co2 = companyRepository.save(new Company("Google"));

        return ResponseEntity.ok(Map.of(
                "candidate1", c1.getId(),
                "candidate2", c2.getId(),
                "company1", co1.getId(),
                "company2", co2.getId()
        ));
    }
}
