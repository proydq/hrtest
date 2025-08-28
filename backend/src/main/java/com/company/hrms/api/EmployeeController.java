package com.company.hrms.api;

import com.company.hrms.api.dto.PageResponse;
import com.company.hrms.domain.Employee;
import com.company.hrms.repo.EmployeeRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/employees")
@CrossOrigin(origins = {"http://localhost:5173"})
public class EmployeeController {
    private final EmployeeRepository employees;

    public EmployeeController(EmployeeRepository employees) {
        this.employees = employees;
    }

    @GetMapping
    public ResponseEntity<PageResponse<Employee>> list(
            @RequestParam(defaultValue = "") String q,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "20") @Min(1) int size
    ) {
        var pageable = PageRequest.of(page, size, Sort.by("id").descending());
        var p = q.isBlank() ? employees.findAll(pageable) : employees.findByLastNameContainingIgnoreCase(q, pageable);
        return ResponseEntity.ok(new PageResponse<>(p.getTotalElements(), p.getContent()));
    }

    @PostMapping
    public ResponseEntity<Employee> create(@Valid @RequestBody Employee body) {
        body.setId(null);
        return ResponseEntity.ok(employees.save(body));
    }
}

