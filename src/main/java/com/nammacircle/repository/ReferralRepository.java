package com.nammacircle.repository;

import com.nammacircle.model.Candidate;
import com.nammacircle.model.Company;
import com.nammacircle.model.Referral;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReferralRepository extends JpaRepository<Referral, Long> {
    boolean existsByCandidateAndCompany(Candidate candidate, Company company);
}
