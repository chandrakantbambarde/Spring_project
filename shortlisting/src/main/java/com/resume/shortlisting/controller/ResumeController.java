package com.resume.shortlisting.controller;

import com.resume.shortlisting.entity.Candidate;
import com.resume.shortlisting.service.ResumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class ResumeController {

    @Autowired
    private ResumeService service;
    
    @Autowired
    private com.resume.shortlisting.repository.CandidateRepository repository;

    @PostMapping("/upload")
    public ResponseEntity<Map<String, Object>> uploadResume(
            @RequestParam("name") String name,
            @RequestParam("email") String email,
            @RequestParam("file") MultipartFile file) {
        
        Map<String, Object> response = new HashMap<>();
        
        try {
             
            Candidate c = service.saveCandidate(name, email, file);
            
           
            response.put("success", true);
            response.put("score", c.getScore());
            response.put("message", "Resume uploaded successfully!");
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            e.printStackTrace();
            response.put("success", false);
            response.put("message", "Error: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
 
    @GetMapping("/shortlisted")
    public List<Candidate> getShortlisted() {
        return repository.findAll().stream()
                .filter(c -> c.getScore() > 30)
                .sorted((c1, c2) -> Integer.compare(c2.getScore(), c1.getScore()))
                .toList();
    }
}