package com.challenge.api.controller;

import com.challenge.api.dto.CreateEmployeeRequest;
import com.challenge.api.model.Employee;
import com.challenge.api.service.EmployeeService;
import java.net.URI;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

/**
 * Spring Web REST Controller
 */
@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    /**
     * Generates mock Employee models for testing
     * @return List of all Employees
     */
    @GetMapping(produces = "application/json")
    public ResponseEntity<List<Employee>> getAllEmployees()
    {
        List<Employee> body = service.findAll();
        //Provide a weak ETag that changes if size of collection changes
        String etag = "W/\"" + body.size() + "\"";
        return ResponseEntity.ok().eTag(etag).body(body);
    }

    /**
     * @param uuid Employee UUID
     * @return Requested Employee if exists
     */
    @GetMapping(value = "/{uuid}", produces = "application/json")
    public ResponseEntity<Employee> getEmployeeByUuid(@PathVariable UUID uuid)
    {
        Employee e = service.findByUuid(uuid);
        //UUID used as a strong ETag for the representation
        String etag = "\"" + e.getUuid() + "\"";
        return ResponseEntity.ok().eTag(etag).body(e);
    }

    /**
     * @param requestBody
     * @return Newly created Employee
     */
    @PostMapping(consumes = "application/json", produces = "application/json")
    public ResponseEntity<Employee> createEmployee(@RequestBody CreateEmployeeRequest requestBody) {
        Employee created = service.create(requestBody);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getUuid())
                .toUri();

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header(HttpHeaders.LOCATION, location.toASCIIString())
                .eTag("\"" + created.getUuid() + "\"")
                .body(created);
    }

    @DeleteMapping("/{uuid}")
    @ResponseStatus(HttpStatus.NO_CONTENT) //Not expecting body
    /**
     * @param uuid Employee UUID
     * @return Delete Employee if exists (additional method for convenience)
     */
    public void deleteEmployee(@PathVariable UUID uuid) {
        service.delete(uuid);
    }

}
