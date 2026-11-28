package com.example.application_tracker;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class JobApplication {
@NotBlank (message = "Company is required")
private String company;

@NotBlank (message = "position is required")
private String position;

@NotNull (message = "status is required")
private ApplicationStatus status;

public JobApplication (String company, String position, ApplicationStatus status) {
    this.company = company;
    this.position = position;
    this.status = status;
}

public String getCompany() {
    return company;
}

public String getPosition() {
    return position;
}

public ApplicationStatus getStatus() {
    return status;
}
}