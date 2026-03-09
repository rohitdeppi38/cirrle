package com.nammacircle.service;

import com.nammacircle.exception.DuplicateReferralException;
import com.nammacircle.model.Candidate;
import com.nammacircle.model.Company;
import com.nammacircle.model.Referral;
import com.nammacircle.repository.CandidateRepository;
import com.nammacircle.repository.CompanyRepository;
import com.nammacircle.repository.ReferralRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReferralService {

    private final ReferralRepository referralRepository;
    private final CandidateRepository candidateRepository;
    private final CompanyRepository companyRepository;

    public ReferralService(ReferralRepository referralRepository,
                           CandidateRepository candidateRepository,
                           CompanyRepository companyRepository) {
        this.referralRepository = referralRepository;
        this.candidateRepository = candidateRepository;
        this.companyRepository = companyRepository;
    }

    @Transactional
    public Referral referCandidate(Long candidateId, Long companyId) {
        Candidate candidate = candidateRepository.findById(candidateId)
                .orElseThrow(() -> new IllegalArgumentException("Candidate not found"));

        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new IllegalArgumentException("Company not found"));

        if (referralRepository.existsByCandidateAndCompany(candidate, company)) {
            throw new DuplicateReferralException(
                    String.format("Candidate %s has already been referred to company %s.", 
                    candidate.getName(), company.getName())
            );
        }

        Referral referral = new Referral(candidate, company);
        return referralRepository.save(referral);
    }
}
