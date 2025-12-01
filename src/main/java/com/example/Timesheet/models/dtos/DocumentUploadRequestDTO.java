package com.example.Timesheet.models.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DocumentUploadRequestDTO {

    @NotNull(message = "Timesheet entry ID is required")
    @Positive(message = "Timesheet entry ID must be a positive number")
    private Long timesheetEntryId;

    @NotBlank(message = "File name cannot be empty")
    private String originalFileName;

}
