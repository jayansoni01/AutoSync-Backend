package com.autosync.backend.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@AllArgsConstructor
public class DashboardStatsDTO {

    private long totalVehicles;
    private BigDecimal totalInventoryValue;
    private long availableVehicles;
    private long soldVehicles;
}
