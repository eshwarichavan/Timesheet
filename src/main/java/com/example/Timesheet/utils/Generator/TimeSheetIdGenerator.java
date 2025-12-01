package com.example.Timesheet.utils.Generator;

import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class TimeSheetIdGenerator {

    // for time sheet generation :
    public static String generate() {
        return "TS-" + UUID.randomUUID().toString()
                .substring(0, 8)
                .toUpperCase();
    }
}
