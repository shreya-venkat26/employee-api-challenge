package com.challenge.api.service;

import com.challenge.api.dto.CreateEmployeeRequest;
import com.challenge.api.model.Employee;
import java.util.List;
import java.util.UUID;

/* API-facing interface */
public interface EmployeeService {
    List<Employee> findAll(); //List all Employees
    Employee findByUuid(UUID uuid); //Find Employee by ID
    Employee create(CreateEmployeeRequest req); //Create an Employee
    void delete(UUID uuid);
}
