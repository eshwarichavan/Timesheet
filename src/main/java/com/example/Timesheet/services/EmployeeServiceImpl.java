package com.example.Timesheet.services;

import com.example.Timesheet.execptions.CustomException;
import com.example.Timesheet.models.dtos.CreateEmployeeDTO;
import com.example.Timesheet.models.dtos.EmployeeResponseDTO;
import com.example.Timesheet.models.dtos.UpdateEmployeeDTO;
import com.example.Timesheet.models.entities.Employees;
import com.example.Timesheet.repositories.EmployeeRepository;
import com.example.Timesheet.utils.Generator.EmployeeIdGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl {

    @Autowired
    private EmployeeRepository employeeRepository;

    //create employee :
    public EmployeeResponseDTO createEmployee(CreateEmployeeDTO dto){
        if(employeeRepository.existsByEmail(dto.getEmail())){
            throw new CustomException("User with Email already exists.", HttpStatus.CONFLICT);
        }

//        if(employeeRepository.findById(dto.getId())){
//            throw new CustomException("Employee Id already exists.",HttpStatus.CONFLICT);
//        }

        String employeeId = EmployeeIdGenerator.generate();


        Employees emp= Employees.builder()
                .employeeId(employeeId)
                .name(dto.getName())
                .email(dto.getEmail())
                .password(dto.getPassword())
                .department(dto.getDepartment())
                .role(dto.getRole())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        employeeRepository.save(emp);
        return mapToResponse(emp);
    }

    //get employee by id :
    public EmployeeResponseDTO getByIdEmployee(Long id){
        Employees emp=employeeRepository.findById(id)
                .orElseThrow(()-> new CustomException("Employee not found",HttpStatus.NOT_FOUND));

        return mapToResponse(emp);
    }

    //get all employees :
    public List<EmployeeResponseDTO> getAllEmployees(){
        return employeeRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    //update employee with id :
    public EmployeeResponseDTO updateEmployee(Long id, UpdateEmployeeDTO dto){
        Employees emp=employeeRepository.findById(id)
                .orElseThrow(()-> new CustomException("Employees not found",HttpStatus.NOT_FOUND));

                emp.setName(dto.getName());
                emp.setDepartment(dto.getDepartment());
                emp.setRole(dto.getRole());

                if(dto.getPassword() != null && !dto.getPassword().isBlank()){
                    emp.setPassword(dto.getPassword());
                }

                emp.setUpdatedAt(LocalDateTime.now());
                employeeRepository.save(emp);
                return mapToResponse(emp);
    }


    // delete employee by id :
    public void deleteEmployee(Long id){
        if(!employeeRepository.existsById(id)){
            throw new CustomException("Employee not found",HttpStatus.NOT_FOUND);
        }
        employeeRepository.deleteById(id);
    }


    // mapper :
    private EmployeeResponseDTO mapToResponse(Employees emp){
        return new EmployeeResponseDTO(
                emp.getId(),
                emp.getEmployeeId(),
                emp.getName(),
                emp.getEmail(),
                emp.getDepartment(),
                emp.getRole(),
                emp.getCreatedAt(),
                emp.getUpdatedAt()
        );
    }
}

