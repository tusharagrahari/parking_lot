package com.parkinglot.strategy;

import com.parkinglot.enums.VehicleType;
import com.parkinglot.models.ParkingSpot;

import java.util.List;

public interface SpotAssignmentStrategy {
    ParkingSpot findSpot(List<ParkingSpot> spots, VehicleType type);
}
