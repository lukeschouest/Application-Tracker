package com.example.application_tracker;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;

@Entity
@Table(name = "job_applications", schema = "tracker")
public class JobApplication {

    @NotBlank (message = "Company is required")
    private String company;

    @NotBlank (message = "position is required")
    private String position;

    @NotBlank (message = "location is required")
    private String location;

    @NotNull (message = "status is required")
    @Enumerated(EnumType.STRING)
    private ApplicationStatus status;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    protected JobApplication() {
    }

    public JobApplication (String company, String position, String location, ApplicationStatus status) {
        this.company = company;
        this.position = position;
        this.location = location;
        this.status = status;
    }

    public String getCompany() {
        return company;
    }


    public String getPosition() {
        return position;
    }

    public String getLocation() {
        return location;
    }

    public ApplicationStatus getStatus() {
        return status;
    }   

    public Long getId() {
        return id;
    }

    public void changeStatus(ApplicationStatus newStatus) {
        this.status = newStatus;
    }

    public void changeCompany(String newCompany) {
        this.company = newCompany;
    }

    public void changePosition(String newPosition) {
        this.position = newPosition;
    }

    public void changeLocation(String newLocation) {
        this.location = newLocation;
    }
}