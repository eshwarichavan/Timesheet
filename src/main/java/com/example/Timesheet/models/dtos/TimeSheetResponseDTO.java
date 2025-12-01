package com.example.Timesheet.models.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class TimeSheetResponseDTO {
    private Long id;
    private String timesheetEntryId;
    private LocalDate workDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private Integer shiftDuration;
    private String description;
    private String employeeId;
    private LocalDateTime createdAt;
}
