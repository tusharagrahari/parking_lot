package com.parkinglot.models;

import com.parkinglot.enums.SpotStatus;
import com.parkinglot.enums.VehicleType;

public class ParkingSpot {
    private String spotId;
    private VehicleType allowedType;
    private SpotStatus status;
    private Vehicle currentVehicle;

    public ParkingSpot(String spotId, VehicleType type) {
        this.spotId = spotId;
        this.allowedType = type;
        this.status = SpotStatus.AVAILABLE;
    }

    public boolean isAvailable() {
        if(status==SpotStatus.AVAILABLE) {
            return true;
        } else {
            return false;
        }
    }

    public Vehicle getCurrentVehicle() {
        return currentVehicle;
    }

    public String getSpotId() {
        return spotId;
    }

    public VehicleType getAllowedType() {
        return allowedType;
    }

    public void park(Vehicle currentVehicle) {
        this.currentVehicle = currentVehicle;
        this.status = SpotStatus.OCCUPIED;
    }

    public void vacate() {
        this.currentVehicle = null;
        this.status = SpotStatus.AVAILABLE;
    }
}
