package com.example.Timesheet.models.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DocumentResponseDTO {

    private Long id;
    private String fileName;
    private String contentType;
    private Long bytesSize;
    private String employeeId;
    private String timesheetEntryId;
    private String downloadUrl;
}
