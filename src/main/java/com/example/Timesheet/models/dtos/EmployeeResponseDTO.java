package com.example.Timesheet.models.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor(force = true)
public class EmployeeResponseDTO {

    private final Long id;
    private final String employeeId;
    private final String name;
    private final String email;
    private final String department;
    private final String role;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;
}
