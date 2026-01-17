package com.resume.shortlisting.service;

import com.resume.shortlisting.entity.Candidate;
import com.resume.shortlisting.repository.CandidateRepository;
import org.apache.tika.Tika;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ResumeService {

    @Autowired
    private CandidateRepository repository;

    private static final String[] KEYWORDS = {
        "Java", "Spring Boot", "MySQL", "Hibernate", "Microservices",
        "HTML", "CSS", "JavaScript", "React", "Angular",
        "Git", "GitHub", "AWS", "Docker", "REST API"
    };

    public Candidate saveCandidate(String name, String email, MultipartFile file) throws Exception {
        Candidate candidate = new Candidate();
        candidate.setName(name);
        candidate.setEmail(email);

        Tika tika = new Tika();
        String content = tika.parseToString(file.getInputStream());


        System.out.println("Extracted Text: " + content);

        candidate.setResumeContent(content);
 
        int score = calculateScore(content);
        candidate.setScore(score);

        return repository.save(candidate);
    }

    private int calculateScore(String content) {
        int score = 0;
        String lowerContent = content.toLowerCase();
        for (String keyword : KEYWORDS) {
            if (lowerContent.contains(keyword.toLowerCase())) {
                score += 5;
            }
        }
        return score;
    }
}