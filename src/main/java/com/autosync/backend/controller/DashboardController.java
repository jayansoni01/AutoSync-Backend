package com.autosync.backend.controller;


import com.autosync.backend.dto.DashboardStatsDTO;
import com.autosync.backend.dto.ExpiryReminderDTO;
import com.autosync.backend.service.DashboardService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/stats")
    public ResponseEntity<DashboardStatsDTO> getStats() {

        return ResponseEntity.ok(
                dashboardService.getStats()
        );
    }

    @GetMapping("/reminders")
    public ResponseEntity<List<ExpiryReminderDTO>> getReminders() {

        return ResponseEntity.ok(
                dashboardService.getReminders()
        );
    }
}
