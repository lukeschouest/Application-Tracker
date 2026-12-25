package com.example.application_tracker;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.data.domain.Sort;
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
        return repository.findAll(Sort.by("id").ascending());
    }

    @PostMapping("/applications")
    public JobApplication addApplication( @Valid @RequestBody JobApplication application) {
        return repository.save(application);
    }

    @PatchMapping("/applications/{id}/status")
    public JobApplication updateStatus(@PathVariable("id") Long id, @Valid @RequestBody UpdateStatusRequest request) {
        JobApplication application = repository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Application not found"));
            
        application.changeStatus(request.getStatus());

        return repository.save(application);
    }

    @PatchMapping("/applications/{id}")
    public JobApplication updateApplication(@PathVariable("id") Long id, @Valid @RequestBody UpdateApplicationRequest request) {
        JobApplication application = repository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND, "Application not found"));

        if (request.getCompany() != null) {
            application.changeCompany(request.getCompany());
        }

        if (request.getPosition() != null) {
            application.changePosition(request.getPosition());
        }

        if (request.getLocation() != null) {
            application.changeLocation(request.getLocation());
        }

        return repository.save(application);
    }

    @DeleteMapping("/applications/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteApplication(@PathVariable("id") Long id) {
        JobApplication application = repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Application not found"));

        repository.delete(application);
    }

}