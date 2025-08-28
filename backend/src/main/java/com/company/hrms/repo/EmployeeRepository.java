package com.company.hrms.repo;

import com.company.hrms.domain.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    Page<Employee> findByLastNameContainingIgnoreCase(String q, Pageable pageable);
}

