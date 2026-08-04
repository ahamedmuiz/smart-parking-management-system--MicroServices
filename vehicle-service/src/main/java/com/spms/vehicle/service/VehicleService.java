package com.spms.vehicle.service;

import com.spms.vehicle.model.Vehicle;
import com.spms.vehicle.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class VehicleService {

    @Autowired
    private VehicleRepository repository;

    public Vehicle registerVehicle(Vehicle vehicle) {
        vehicle.setStatus("IN_TRANSIT");
        return repository.save(vehicle);
    }

    public List<Vehicle> getVehiclesByUser(Long userId) {
        return repository.findByUserId(userId);
    }

    public Vehicle simulateEntryExit(Long id, String action) {
        Optional<Vehicle> vehicleOpt = repository.findById(id);
        if (vehicleOpt.isPresent()) {
            Vehicle vehicle = vehicleOpt.get();
            if ("ENTRY".equalsIgnoreCase(action)) {
                vehicle.setStatus("PARKED");
            } else if ("EXIT".equalsIgnoreCase(action)) {
                vehicle.setStatus("IN_TRANSIT");
            }
            return repository.save(vehicle);
        }
        throw new RuntimeException("Vehicle not found with id: " + id);
    }
}