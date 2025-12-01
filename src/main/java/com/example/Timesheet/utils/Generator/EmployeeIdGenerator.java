package com.example.Timesheet.utils.Generator;

import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class EmployeeIdGenerator {

    // for employee id generation :
    public static String generate() {
        return "EMP-" + UUID.randomUUID().toString()
                .substring(0, 8)
                .toUpperCase();
    }
}
