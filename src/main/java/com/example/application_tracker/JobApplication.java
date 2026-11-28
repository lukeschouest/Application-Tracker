package com.example.application_tracker;
import jakarta.validation.constraints.NotBlank;

public class JobApplication {
@NotBlank (message = "Company is required")
private String company;

@NotBlank (message = "position is required")
private String position;

@NotBlank (message = "status is required")
private String status;

public JobApplication (String company, String position, String status) {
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

public String getStatus() {
    return status;
}
}