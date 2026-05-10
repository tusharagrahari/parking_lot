package com.parkinglot.models;
import java.util.List;

public class ParkingFloor {
    private String floorId;
    private List<ParkingSpot> spots;

    public ParkingFloor(String floorId, List<ParkingSpot> spots) {
        this.floorId = floorId;
        this.spots = spots;
    }

    public List<ParkingSpot> getSpots() { return spots; }
    public String getFloorId() { return floorId; }
}
