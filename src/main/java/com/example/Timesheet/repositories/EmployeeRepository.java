package com.example.Timesheet.repositories;

import com.example.Timesheet.models.entities.Employees;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employees,Long> {

    Optional<Employees> findByEmployeeId(String employeeId);
    Optional<Employees> findByEmail(String email);

    boolean existsByEmail(String email);
    boolean existsByEmployeeId(String employeeId);
}

