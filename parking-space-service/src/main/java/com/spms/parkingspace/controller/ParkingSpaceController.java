package com.spms.parkingspace.controller;

import com.spms.parkingspace.model.ParkingSpace;
import com.spms.parkingspace.service.ParkingSpaceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/parking-spaces")
public class ParkingSpaceController {

    @Autowired
    private ParkingSpaceService service;

    @PostMapping
    public ResponseEntity<ParkingSpace> addParkingSpace(@RequestBody ParkingSpace space) {
        return ResponseEntity.ok(service.createParkingSpace(space));
    }

    @GetMapping
    public ResponseEntity<List<ParkingSpace>> getAllSpaces() {
        return ResponseEntity.ok(service.getAllSpaces());
    }

    @GetMapping("/available")
    public ResponseEntity<List<ParkingSpace>> getAvailableSpaces(@RequestParam(required = false) String location) {
        return ResponseEntity.ok(service.getAvailableSpaces(location));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<ParkingSpace> updateStatus(@PathVariable Long id, @RequestParam String status) {
        return ResponseEntity.ok(service.updateStatus(id, status));
    }
}