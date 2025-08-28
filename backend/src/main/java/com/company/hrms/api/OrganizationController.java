package com.company.hrms.api;

import com.company.hrms.api.dto.PageResponse;
import com.company.hrms.domain.Organization;
import com.company.hrms.repo.OrganizationRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/organizations")
@CrossOrigin(origins = {"http://localhost:5173"})
public class OrganizationController {

    private final OrganizationRepository organizations;

    public OrganizationController(OrganizationRepository organizations) {
        this.organizations = organizations;
    }

    @GetMapping
    public ResponseEntity<PageResponse<Organization>> list(
            @RequestParam(defaultValue = "") String q,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "20") @Min(1) int size
    ) {
        var pageable = PageRequest.of(page, size, Sort.by("id").descending());
        var p = q.isBlank() ? organizations.findAll(pageable) : organizations.findByNameContainingIgnoreCase(q, pageable);
        return ResponseEntity.ok(new PageResponse<>(p.getTotalElements(), p.getContent()));
    }

    @PostMapping
    public ResponseEntity<Organization> create(@Valid @RequestBody Organization body) {
        body.setId(null);
        return ResponseEntity.ok(organizations.save(body));
    }
}

