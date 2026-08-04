package com.spms.parkingspace.service;

import com.spms.parkingspace.model.ParkingSpace;
import com.spms.parkingspace.repository.ParkingSpaceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ParkingSpaceService {

    @Autowired
    private ParkingSpaceRepository repository;

    public ParkingSpace createParkingSpace(ParkingSpace space) {
        space.setStatus("AVAILABLE");
        return repository.save(space);
    }

    public List<ParkingSpace> getAllSpaces() {
        return repository.findAll();
    }

    public List<ParkingSpace> getAvailableSpaces(String location) {
        if (location != null && !location.isEmpty()) {
            return repository.findByLocationAndStatus(location, "AVAILABLE");
        }
        return repository.findByStatus("AVAILABLE");
    }

    public ParkingSpace updateStatus(Long id, String status) {
        Optional<ParkingSpace> spaceOpt = repository.findById(id);
        if (spaceOpt.isPresent()) {
            ParkingSpace space = spaceOpt.get();
            space.setStatus(status);
            return repository.save(space);
        }
        throw new RuntimeException("Parking Space not found with id: " + id);
    }
}