package com.example.application_tracker;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class UpdateApplicationRequest {
    @Pattern(regexp = "(?s).*\\S.*", message = "Company must not be blank")
    private String company;

    @Pattern(regexp = "(?s).*\\S.*", message = "Position must not be blank")
    private String position;

    @Pattern(regexp = "(?s).*\\S.*", message = "Location must not be blank")
    private String location;

    public String getCompany() {
        return company;
    }

    public String getPosition() {
        return position;
    }

    public String getLocation() {
        return location;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void setLocation(String location) {
       this.location = location;
    }
}
