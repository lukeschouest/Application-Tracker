package com.example.application_tracker;
import jakarta.validation.constraints.NotBlank;


public class UpdateApplicationRequest {
    @NotBlank(message = "Company is required")
    private String company;

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }
}
