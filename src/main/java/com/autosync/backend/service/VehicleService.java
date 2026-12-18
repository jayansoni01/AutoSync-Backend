package com.autosync.backend.service;


import com.autosync.backend.entity.Vehicle;
import com.autosync.backend.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    // Add vehicle
    public Vehicle addVehicle(Vehicle vehicle) {

        if (vehicleRepository.existsByRegistrationNo(
                vehicle.getRegistrationNo())) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Registration number already exists"
            );
        }

        vehicle.setVehicleId(null);

        return vehicleRepository.save(vehicle);
    }

    // Get all vehicles
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    // Get vehicle by ID
    public Vehicle getVehicleById(Long id) {
        return vehicleRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Vehicle not found"
                ));
    }

    // Update vehicle
    public Vehicle updateVehicle(Long id, Vehicle updatedVehicle) {

        Vehicle existingVehicle = getVehicleById(id);

        if (!existingVehicle.getRegistrationNo().equals(
                updatedVehicle.getRegistrationNo())
                && vehicleRepository.existsByRegistrationNo(
                updatedVehicle.getRegistrationNo())) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Registration number already exists"
            );
        }

        existingVehicle.setBrand(updatedVehicle.getBrand());
        existingVehicle.setYear(updatedVehicle.getYear());
        existingVehicle.setModel(updatedVehicle.getModel());
        existingVehicle.setRegistrationNo(updatedVehicle.getRegistrationNo());
        existingVehicle.setPrice(updatedVehicle.getPrice());
        existingVehicle.setStatus(updatedVehicle.getStatus());
        existingVehicle.setInsuranceExpiry(updatedVehicle.getInsuranceExpiry());
        existingVehicle.setPucExpiry(updatedVehicle.getPucExpiry());

        return vehicleRepository.save(existingVehicle);
    }

    // Delete vehicle
    public void deleteVehicle(Long id) {

        Vehicle vehicle = getVehicleById(id);

        vehicleRepository.delete(vehicle);
    }
}
