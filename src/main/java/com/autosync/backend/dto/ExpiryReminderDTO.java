package com.autosync.backend.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@AllArgsConstructor
public class ExpiryReminderDTO {

    private Long vehicleId;
    private String brand;
    private String model;
    private String registrationNo;
    private String reminderType;
    private LocalDate expiryDate;
    private long daysRemaining;
    private String reminderStatus;
}
