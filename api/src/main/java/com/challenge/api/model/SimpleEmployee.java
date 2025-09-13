package com.challenge.api.model;

import java.time.Instant;
import java.util.UUID;

/**
 * Every attribute within the Employee class is accessible in JSON
 */
public class SimpleEmployee implements Employee {

    private UUID uuid;
    private String firstName;
    private String lastName;
    private String fullName;
    private Integer salary;
    private Integer age;
    private String jobTitle;
    private String email;
    private Instant contractHireDate;
    private Instant contractTerminationDate;

    public SimpleEmployee() {

    }

    //Constructor used by the service
    public SimpleEmployee(
            UUID uuid,
            String firstName,
            String lastName,
            Integer salary,
            Integer age,
            String jobTitle,
            String email,
            Instant contractHireDate,
            Instant contractTerminationDate) {
        this.uuid = uuid;
        this.firstName = firstName;
        this.lastName = lastName;
        this.fullName = computeFullName(firstName, lastName);
        this.salary = salary;
        this.age = age;
        this.jobTitle = jobTitle;
        this.email = email;
        this.contractHireDate = contractHireDate;
        this.contractTerminationDate = contractTerminationDate;
    }

    @Override public UUID getUuid() { return uuid; }
    @Override public void setUuid(UUID uuid) { this.uuid = uuid; }

    @Override public String getFirstName() { return firstName; }
    @Override public void setFirstName(String name) { this.firstName = name; this.fullName = computeFullName(name, this.lastName); }

    @Override public String getLastName() { return lastName; }
    @Override public void setLastName(String name) { this.lastName = name; this.fullName = computeFullName(this.firstName, name); }

    @Override public String getFullName() { return fullName; }
    @Override public void setFullName(String name) { this.fullName = name; } // allow explicit override if needed

    @Override public Integer getSalary() { return salary; }
    @Override public void setSalary(Integer salary) { this.salary = salary; }

    @Override public Integer getAge() { return age; }
    @Override public void setAge(Integer age) { this.age = age; }

    @Override public String getJobTitle() { return jobTitle; }
    @Override public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }

    @Override public String getEmail() { return email; }
    @Override public void setEmail(String email) { this.email = email; }

    @Override public Instant getContractHireDate() { return contractHireDate; }
    @Override public void setContractHireDate(Instant date) { this.contractHireDate = date; }

    @Override public Instant getContractTerminationDate() { return contractTerminationDate; }
    @Override public void setContractTerminationDate(Instant date) { this.contractTerminationDate = date; }

    //Computation of full name - Likely used by service
    private static String computeFullName(String first, String last) {
        String f = first == null ? "" : first.trim();
        String l = last == null ? "" : last.trim();
        return (f + " " + l).trim();
    }
}
