package com.example.Timesheet.utils.Generator;

import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class DocumentIdGenerator {

    // for Document id generation :
    public static String generate() {
        return "DOC-" + UUID.randomUUID().toString()
                .substring(0, 8)
                .toUpperCase();
    }
}
