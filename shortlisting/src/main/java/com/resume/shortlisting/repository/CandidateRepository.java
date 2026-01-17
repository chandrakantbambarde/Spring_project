package com.resume.shortlisting.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.resume.shortlisting.entity.Candidate;

public interface CandidateRepository extends JpaRepository <Candidate, Long>{

    
} 
