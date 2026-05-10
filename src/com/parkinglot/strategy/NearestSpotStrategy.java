package com.parkinglot.strategy;

import com.parkinglot.enums.VehicleType;
import com.parkinglot.models.ParkingSpot;

import java.util.List;

public class NearestSpotStrategy implements SpotAssignmentStrategy{
    @Override
    public ParkingSpot findSpot(List<ParkingSpot> spots, VehicleType type) {
        for (ParkingSpot spot : spots){
            if(spot.isAvailable() && spot.getAllowedType()==type){
                return spot;
            }
        }
        return null;
    }
}
