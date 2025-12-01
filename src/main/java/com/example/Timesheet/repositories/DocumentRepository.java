package com.example.Timesheet.repositories;

import com.example.Timesheet.models.entities.Document;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DocumentRepository extends JpaRepository<Document,Long> {


    List<Document> findByEmployee_EmployeeId(String employeeId);

    List<Document> findByTimesheetEntry_TimesheetEntryId(String timesheetEntryId);

}
