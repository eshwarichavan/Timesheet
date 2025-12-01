package com.example.Timesheet.services;

import com.example.Timesheet.models.dtos.DocumentResponseDTO;
import com.example.Timesheet.models.entities.Document;
import com.example.Timesheet.models.entities.Employees;
import com.example.Timesheet.models.entities.TimeSheetEntry;
import com.example.Timesheet.repositories.DocumentRepository;
import com.example.Timesheet.repositories.EmployeeRepository;
import com.example.Timesheet.repositories.TimeSheetEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileOutputStream;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class DocumentServiceImpl {

    @Autowired
    private DocumentRepository documentRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private TimeSheetEntryRepository timeSheetEntryRepository;



    @Value("${files.storage-path}")
    private String storagePath;

    public DocumentServiceImpl(DocumentRepository documentRepository,
                               EmployeeRepository employeeRepository,
                               TimeSheetEntryRepository timeSheetEntryRepository) {
        this.documentRepository = documentRepository;
        this.employeeRepository = employeeRepository;
        this.timeSheetEntryRepository = timeSheetEntryRepository;
    }

    // valid format check :
    private void validateFileType(MultipartFile file) {
        String type = file.getContentType();

        if (!(
                type.equals("text/csv") ||
                        type.equals("application/vnd.ms-excel") ||
                        type.equals("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")
        )) {
            throw new RuntimeException("Only CSV/Excel files allowed!");
        }
    }


    public DocumentResponseDTO uploadDocument(String employeeId,
                                              String tsId,
                                              MultipartFile file) {

        validateFileType(file);

        Employees employee = employeeRepository.findByEmployeeId(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        TimeSheetEntry ts = timeSheetEntryRepository.findByTimesheetEntryId(tsId)
                .orElseThrow(() -> new RuntimeException("Timesheet not found"));

        try {
            File folder = new File(storagePath);
            if (!folder.exists()) folder.mkdirs();

            String filePath = storagePath + System.currentTimeMillis() + "_" + file.getOriginalFilename();
            FileOutputStream fos = new FileOutputStream(filePath);
            fos.write(file.getBytes());
            fos.close();

            Document doc = Document.builder()
                    .fileName(file.getOriginalFilename())
                    .contentType(file.getContentType())
                    .bytesSize(file.getSize())
                    .storagePath(filePath)
                    .uploadedAt(LocalDateTime.now())
                    .employee(employee)
                    .timesheetEntry(ts)
                    .build();

            documentRepository.save(doc);

            return toDto(doc);

        } catch (Exception e) {
            throw new RuntimeException("File upload failed: " + e.getMessage());
        }
    }


    // search by employee
    public List<DocumentResponseDTO> getDocumentsByEmployee(String employeeId) {
        return documentRepository.findByEmployee_EmployeeId(employeeId)
                .stream()
                .map(this::toDto)
                .toList();
    }


    //  search by timesheet
    public List<DocumentResponseDTO> getDocumentsByTimesheet(String tsId) {
        return documentRepository.findByTimesheetEntry_TimesheetEntryId(tsId)
                .stream()
                .map(this::toDto)
                .toList();
    }



    // download :
    public File download(Long id) {
        Document doc = documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found"));

        return new File(doc.getStoragePath());
    }

    // delete :
    public void deleteDocument(Long id) {
        Document doc = documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found"));

        File file = new File(doc.getStoragePath());
        if (file.exists()) file.delete();

        documentRepository.delete(doc);
    }


    //mapper :
    private DocumentResponseDTO toDto(Document d) {
        return DocumentResponseDTO.builder()
                .id(d.getId())
                .fileName(d.getFileName())
                .contentType(d.getContentType())
                .bytesSize(d.getBytesSize())
                .employeeId(d.getEmployee().getEmployeeId())
                .timesheetEntryId(
                        d.getTimesheetEntry() != null ? d.getTimesheetEntry().getTimesheetEntryId() : null
                )
                .downloadUrl("/api/document/download/" + d.getId())
                .build();
    }
}
