package com.example.Timesheet.controllers;

import com.example.Timesheet.models.dtos.TimeSheetRequestDTO;
import com.example.Timesheet.models.dtos.TimeSheetResponseDTO;
import com.example.Timesheet.services.TimeSheetServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/timesheet")
@Tag(name = "Timesheet entry API", description ="This is timesheet controller API to manage all the operations of timesheet.")  //for swagger
public class TimeSheetController {

    @Autowired
    private TimeSheetServiceImpl timeSheetService;

    // submit :
    @PostMapping("/submit/{employeeId}")
    @Operation(summary = "Submit timesheet")
    public ResponseEntity<TimeSheetResponseDTO> submitTimesheet(
            @PathVariable String employeeId,
            @Valid
            @RequestBody TimeSheetRequestDTO dto) {

        return ResponseEntity.ok(timeSheetService.submitTimesheet(employeeId, dto));
    }


    // get all timesheets for employee
    @GetMapping("/employee/{employeeId}")
    @Operation(summary = "get all timesheets for employee")
    public ResponseEntity<List<TimeSheetResponseDTO>> getAllForEmployee(
            @PathVariable String employeeId) {

        return ResponseEntity.ok(timeSheetService.getTimesheetsByEmployee(employeeId));
    }


    // get on timesheet entry by id :
    @GetMapping("/{id}")
    @Operation(summary = "get on timesheet entry by id")
    public ResponseEntity<TimeSheetResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(timeSheetService.getTimesheet(id));
    }


    // Search by date range:
    @GetMapping("/search/{employeeId}")
    @Operation(summary = " Search by date range")
    public ResponseEntity<List<TimeSheetResponseDTO>> searchByDateRange(
            @PathVariable String employeeId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {

        return ResponseEntity.ok(timeSheetService.searchTimesheets(employeeId, from, to));
    }


    //update by  id
    @PutMapping("/{id}")
    @Operation(summary = "update by  id")
    public ResponseEntity<TimeSheetResponseDTO> updateTimesheet(
            @PathVariable Long id,
            @Valid
            @RequestBody TimeSheetRequestDTO dto) {

        return ResponseEntity.ok(timeSheetService.updateTimesheet(id, dto));
    }


    // Delete by id
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete by id")
    public String deleteTimesheet(@PathVariable Long id) {
        timeSheetService.deleteTimesheet(id);
        return "Timesheet entry deleted successfully";
    }
}
