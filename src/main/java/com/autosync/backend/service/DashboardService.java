package com.autosync.backend.service;


import com.autosync.backend.dto.DashboardStatsDTO;
import com.autosync.backend.dto.ExpiryReminderDTO;
import com.autosync.backend.entity.Vehicle;
import com.autosync.backend.enums.VehicleStatus;
import com.autosync.backend.repository.VehicleRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final VehicleRepository vehicleRepository;

    private static final int REMINDER_DAYS = 15;

    // Dashboard statistics
    public DashboardStatsDTO getStats() {

        List<Vehicle> vehicles = vehicleRepository.findAll();

        long totalVehicles = 0;
        long availableVehicles = 0;
        long soldVehicles = 0;

        BigDecimal totalInventoryValue = BigDecimal.ZERO;

        for (Vehicle vehicle : vehicles) {

            if (vehicle.getStatus() == VehicleStatus.SOLD) {
                soldVehicles++;
            } else {
                totalVehicles++;

                totalInventoryValue = totalInventoryValue
                        .add(vehicle.getPrice());
            }

            if (vehicle.getStatus() == VehicleStatus.AVAILABLE) {
                availableVehicles++;
            }
        }

        return new DashboardStatsDTO(
                totalVehicles,
                totalInventoryValue,
                availableVehicles,
                soldVehicles
        );
    }

    // Insurance and PUC expiry reminders
    public List<ExpiryReminderDTO> getReminders() {

        List<Vehicle> vehicles = vehicleRepository.findAll();

        List<ExpiryReminderDTO> reminders = new ArrayList<>();

        LocalDate today = LocalDate.now();

        for (Vehicle vehicle : vehicles) {

            // Ignore sold vehicles
            if (vehicle.getStatus() == VehicleStatus.SOLD) {
                continue;
            }

            checkExpiry(
                    vehicle,
                    "INSURANCE",
                    vehicle.getInsuranceExpiry(),
                    today,
                    reminders
            );

            checkExpiry(
                    vehicle,
                    "PUC",
                    vehicle.getPucExpiry(),
                    today,
                    reminders
            );
        }

        // Display the most urgent reminders first
        reminders.sort(
                Comparator.comparingLong(
                        ExpiryReminderDTO::getDaysRemaining
                )
        );

        return reminders;
    }

    // Common method for checking expiry dates
    private void checkExpiry(
            Vehicle vehicle,
            String reminderType,
            LocalDate expiryDate,
            LocalDate today,
            List<ExpiryReminderDTO> reminders) {

        long daysRemaining = ChronoUnit.DAYS.between(
                today, expiryDate
        );

        if (daysRemaining <= REMINDER_DAYS) {

            String reminderStatus;

            if (daysRemaining < 0) {
                reminderStatus = "EXPIRED";
            } else if (daysRemaining == 0) {
                reminderStatus = "EXPIRES_TODAY";
            } else {
                reminderStatus = "EXPIRING_SOON";
            }

            reminders.add(new ExpiryReminderDTO(
                    vehicle.getVehicleId(),
                    vehicle.getBrand(),
                    vehicle.getModel(),
                    vehicle.getRegistrationNo(),
                    reminderType,
                    expiryDate,
                    daysRemaining,
                    reminderStatus
            ));
        }
    }
}