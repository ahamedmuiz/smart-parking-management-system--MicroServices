package com.spms.parkingspace.repository;

import com.spms.parkingspace.model.ParkingSpace;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ParkingSpaceRepository extends JpaRepository<ParkingSpace, Long> {

    List<ParkingSpace> findByStatus(String status);
    List<ParkingSpace> findByLocationAndStatus(String location, String status);
}