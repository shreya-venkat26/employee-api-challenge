package com.challenge.api.service;

import com.challenge.api.dto.CreateEmployeeRequest;
import com.challenge.api.model.Employee;
import com.challenge.api.model.SimpleEmployee;
import jakarta.annotation.PostConstruct;
import java.time.Instant;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

/**
 * Data store in lieu of a full database for the resources
 */
@Service
public class SavedEmployeeService implements EmployeeService {

    private final Map<UUID, SimpleEmployee> store = new ConcurrentHashMap<>();

    @PostConstruct
    void seed() {
        Instant now = Instant.now();
        SimpleEmployee a = new SimpleEmployee(
                UUID.fromString("11111111-1111-1111-1111-111111111111"),
                "Jane", "Doe", 120000, 28, "CISO",
                "jane.doe@reliaquest.com", now, null);

        SimpleEmployee b = new SimpleEmployee(
                UUID.fromString("22222222-2222-2222-2222-222222222222"),
                "John", "Smith", 100000, 30, "CEO",
                "john.smith@reliaquest.com", now, null);

        store.put(a.getUuid(), a);
        store.put(b.getUuid(), b);
    }

    @Override
    public List<Employee> findAll() {
        return store.values().stream()
                .sorted(Comparator.comparing(SimpleEmployee::getLastName, Comparator.nullsLast(String::compareToIgnoreCase))
                                 .thenComparing(SimpleEmployee::getFirstName, Comparator.nullsLast(String::compareToIgnoreCase)))
                .map(e -> (Employee) e)
                .toList();
    }

    @Override
    public Employee findByUuid(UUID uuid) {
        SimpleEmployee e = store.get(uuid);
        if (e == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found: " + uuid);
        }
        return e;
    }

    @Override
    public Employee create(CreateEmployeeRequest req) {
        //Ensuring unique email
        if (req.email() != null) {
            boolean exists = store.values().stream()
                    .anyMatch(e -> req.email().equalsIgnoreCase(String.valueOf(e.getEmail())));
            if (exists) throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }

        SimpleEmployee e = new SimpleEmployee();
        e.setUuid(UUID.randomUUID());
        e.setFirstName(req.firstName());
        e.setLastName(req.lastName());
        e.setSalary(req.salary());
        e.setAge(req.age());
        e.setJobTitle(req.jobTitle());
        e.setEmail(req.email());
        e.setContractHireDate(Instant.now());
        e.setContractTerminationDate(null);

        store.put(e.getUuid(), e);
        return e;
    }

    @Override
    public void delete(UUID uuid) {
        var removed = store.remove(uuid);
        if (removed == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found: " + uuid);
        }
    }
}
