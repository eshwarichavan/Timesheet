package com.example.Timesheet.controllers;

import com.example.Timesheet.models.dtos.CreateEmployeeDTO;
import com.example.Timesheet.models.dtos.EmployeeResponseDTO;
import com.example.Timesheet.models.dtos.UpdateEmployeeDTO;
import com.example.Timesheet.services.EmployeeServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@Tag(name = "Employee API", description ="This is employee controller API to manage all the operations of employee.")  //for swagger
public class EmployeeController {

    @Autowired
    private EmployeeServiceImpl employeeService;

    //Create employee :
    @PostMapping
    @Operation(summary = "create employee")
    public ResponseEntity<EmployeeResponseDTO> create(
            @Valid
            @RequestBody CreateEmployeeDTO dto){
        return ResponseEntity.ok(employeeService.createEmployee(dto));
    }

    //get all
    @GetMapping
    @Operation(summary = "get all")
    public List<EmployeeResponseDTO> getAll(){
        return employeeService.getAllEmployees();
    }

    //get by id
    @GetMapping("/{id}")
    @Operation(summary = "get by id")
    public ResponseEntity<EmployeeResponseDTO> getById(@PathVariable Long id){
        return ResponseEntity.ok(employeeService.getByIdEmployee(id));

    }

    //update
    @PutMapping("/{id}")
    @Operation(summary = "update by id")
    public ResponseEntity<EmployeeResponseDTO> updateEmployees(
            @Valid
            @PathVariable Long id,
            @RequestBody UpdateEmployeeDTO dto){
        return ResponseEntity.ok(employeeService.updateEmployee(id,dto));
    }

    //delete
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete by id")
    public String delete(@PathVariable Long id){
        employeeService.deleteEmployee(id);
        return "User deleted successfully";
    }


}
