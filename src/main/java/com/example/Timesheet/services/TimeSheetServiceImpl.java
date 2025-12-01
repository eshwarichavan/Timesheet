    package com.example.Timesheet.services;

    import com.example.Timesheet.models.dtos.TimeSheetRequestDTO;
    import com.example.Timesheet.models.dtos.TimeSheetResponseDTO;
    import com.example.Timesheet.models.entities.Employees;
    import com.example.Timesheet.models.entities.TimeSheetEntry;
    import com.example.Timesheet.repositories.EmployeeRepository;
    import com.example.Timesheet.repositories.TimeSheetEntryRepository;
    import com.example.Timesheet.utils.Generator.TimeSheetIdGenerator;
    import org.hibernate.annotations.SecondaryRow;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.stereotype.Service;

    import java.time.Duration;
    import java.time.LocalDate;
    import java.time.LocalDateTime;
    import java.util.List;

    @Service
    public class TimeSheetServiceImpl {

        @Autowired
        private TimeSheetEntryRepository timeSheetRepository;

        @Autowired
        private EmployeeRepository employeeRepository;


        // SUBMIT TIME SHEET :
        public TimeSheetResponseDTO submitTimesheet(String empId, TimeSheetRequestDTO dto) {

            Employees emp = employeeRepository.findByEmployeeId(empId)
                    .orElseThrow(() -> new RuntimeException("Employee not found"));

            int duration = (int) Duration.between(dto.getStartTime(), dto.getEndTime()).toHours();

            TimeSheetEntry entry = TimeSheetEntry.builder()
                    .timesheetEntryId(TimeSheetIdGenerator.generate())
                    .workDate(dto.getWorkDate())
                    .startTime(dto.getStartTime())
                    .endTime(dto.getEndTime())
                    .shiftDuration(duration)
                    .description(dto.getDescription())
                    .employee(emp)
                    .createdAt(LocalDateTime.now())
                    .updatedAt(LocalDateTime.now())
                    .build();

            timeSheetRepository.save(entry);

            return toDto(entry);
        }


        // get time sheet :
        public TimeSheetResponseDTO getTimesheet(Long id) {
            return timeSheetRepository.findById(id)
                    .map(this::toDto)
                    .orElseThrow(() -> new RuntimeException("Timesheet not found"));
        }

        // GET TIME SHEET BY EMPLOYEE ID :
        public List<TimeSheetResponseDTO> getTimesheetsByEmployee(String empCode) {

            return timeSheetRepository.findByEmployee_EmployeeId(empCode)
                    .stream()
                    .map(this::toDto)
                    .toList();
        }


        // UPDATE TIME SHEET
        public TimeSheetResponseDTO updateTimesheet(Long id, TimeSheetRequestDTO dto) {
            TimeSheetEntry entry = timeSheetRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Timesheet not found"));

            entry.setWorkDate(dto.getWorkDate());
            entry.setStartTime(dto.getStartTime());
            entry.setEndTime(dto.getEndTime());
            entry.setDescription(dto.getDescription());
            entry.setShiftDuration(
                    (int) Duration.between(dto.getStartTime(), dto.getEndTime()).toHours()
            );
            entry.setUpdatedAt(java.time.LocalDateTime.now());

            timeSheetRepository.save(entry);

            return toDto(entry);
        }


        //DELETE :
        public void deleteTimesheet(Long id) {
            timeSheetRepository.deleteById(id);
        }



        // SEARCH TIME SHEET :
        public List<TimeSheetResponseDTO> searchTimesheets(String empCode, LocalDate from, LocalDate to) {

            return timeSheetRepository.findByEmployee_EmployeeIdAndWorkDateBetween(
                            empCode, from, to
                    )
                    .stream()
                    .map(this::toDto)
                    .toList();
        }



        // MAPPER :
        private TimeSheetResponseDTO toDto(TimeSheetEntry e) {
            return TimeSheetResponseDTO.builder()
                    .id(e.getId())
                    .timesheetEntryId(e.getTimesheetEntryId())
                    .workDate(e.getWorkDate())
                    .startTime(e.getStartTime())
                    .endTime(e.getEndTime())
                    .shiftDuration(e.getShiftDuration())
                    .description(e.getDescription())
                    .employeeId(e.getEmployee().getEmployeeId())
                    .build();
        }
    }
