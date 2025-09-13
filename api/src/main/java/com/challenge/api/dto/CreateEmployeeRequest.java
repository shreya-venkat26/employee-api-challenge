package com.challenge.api.dto;

/**
 * Minimal request body for POST /api/v1/employee
 */
public record CreateEmployeeRequest(
        String firstName,
        String lastName,
        Integer salary,
        Integer age,
        String jobTitle,
        String email) 
        {}
