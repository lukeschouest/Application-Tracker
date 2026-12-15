package com.example.application_tracker;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;
import java.util.List;

@RestController
public class ApplicationController {

    private final JobApplicationRepository repository;

    public ApplicationController(JobApplicationRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/applications")
    public List<JobApplication> getApplication() {
        return repository.findAll();
    }

    @PostMapping("/applications")
    public JobApplication addApplication( @Valid @RequestBody JobApplication application) {
        return repository.save(application);
    }
    
}