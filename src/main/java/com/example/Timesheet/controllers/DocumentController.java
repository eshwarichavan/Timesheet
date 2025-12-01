package com.example.Timesheet.controllers;

import com.example.Timesheet.models.dtos.DocumentResponseDTO;
import com.example.Timesheet.services.DocumentServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

@RestController
@RequestMapping("/api/document")
@Tag(name = "Document API", description ="This is document controller API to manage all the operations of document.")  //for swagger
public class DocumentController {

    @Autowired
    private DocumentServiceImpl documentService;


    // upload :
    @PostMapping("/upload/{employeeId}/{timesheetId}")
    @Operation(summary = "upload document employee")
    public ResponseEntity<DocumentResponseDTO> upload(
            @PathVariable String employeeId,
            @PathVariable String timesheetId,
            @RequestParam("file") MultipartFile file) {

        return ResponseEntity.ok(documentService.uploadDocument(employeeId, timesheetId, file));
    }


    // docs by employee :
    @GetMapping("/employee/{employeeId}")
    @Operation(summary = "get docs by employee")
    public ResponseEntity<List<DocumentResponseDTO>> docsByEmployee(@PathVariable String employeeId) {
        return ResponseEntity.ok(documentService.getDocumentsByEmployee(employeeId));
    }


    // get by timesheet :
    @GetMapping("/timesheet/{tsId}")
    @Operation(summary = "get doc by timesheet ")
    public ResponseEntity<List<DocumentResponseDTO>> docsByTimesheet(@PathVariable String tsId) {
        return ResponseEntity.ok(documentService.getDocumentsByTimesheet(tsId));
    }


    // download :
    @GetMapping("/download/{id}")
    @Operation(summary = "download document by id")
    public ResponseEntity<byte[]> download(@PathVariable Long id) throws Exception {

        File file = documentService.download(id);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + file.getName() + "\"")
                .body(Files.readAllBytes(file.toPath()));
    }


    // delete :
    @DeleteMapping("/{id}")
    @Operation(summary = "delete document by id")
    public String delete(@PathVariable Long id) {
        documentService.deleteDocument(id);
        return "Document deleted successfully";
    }

}
