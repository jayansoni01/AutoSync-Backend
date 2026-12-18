package com.autosync.backend.entity;


import com.autosync.backend.enums.VehicleStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "vehicles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long vehicleId;

    @NotBlank
    @Column(nullable = false, length = 50)
    private String brand;

    @NotNull
    @Min(1886)
    @Column(nullable = false)
    private Integer year;

    @NotBlank
    @Column(nullable = false, length = 100)
    private String model;

    @NotBlank
    @Column(nullable = false, unique = true, length = 20)
    private String registrationNo;

    @NotNull
    @Positive
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private VehicleStatus status = VehicleStatus.AVAILABLE;

    @NotNull
    @Column(nullable = false)
    private LocalDate insuranceExpiry;

    @NotNull
    @Column(nullable = false)
    private LocalDate pucExpiry;
}
