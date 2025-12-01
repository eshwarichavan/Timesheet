package com.example.Timesheet.repositories;

import com.example.Timesheet.models.entities.TimeSheetEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface TimeSheetEntryRepository extends JpaRepository<TimeSheetEntry,Long> {

    List<TimeSheetEntry> findByEmployee_EmployeeId(String employeeCode);

    List<TimeSheetEntry> findByEmployee_EmployeeIdAndWorkDateBetween(
            String employeeCode,
            LocalDate from,
            LocalDate to
    );

    Optional<TimeSheetEntry> findByTimesheetEntryId(String tsId);
}
