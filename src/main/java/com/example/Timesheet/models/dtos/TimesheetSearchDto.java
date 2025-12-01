package com.example.Timesheet.models.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TimesheetSearchDto {

    @NotNull(message = "Start date is required")
    private LocalDate from;

    @NotNull(message = "End date is required")
    private LocalDate to;
}
