package com.spms.vehicle.controller;

import com.spms.vehicle.model.Vehicle;
import com.spms.vehicle.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    @Autowired
    private VehicleService service;

    @PostMapping
    public ResponseEntity<Vehicle> registerVehicle(@RequestBody Vehicle vehicle) {
        return ResponseEntity.ok(service.registerVehicle(vehicle));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Vehicle>> getVehiclesByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(service.getVehiclesByUser(userId));
    }

    @PutMapping("/{id}/simulate")
    public ResponseEntity<Vehicle> simulateEntryExit(@PathVariable Long id, @RequestParam String action) {
        return ResponseEntity.ok(service.simulateEntryExit(id, action));
    }
}