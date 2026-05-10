package com.parkinglot;

import com.parkinglot.enums.VehicleType;
import com.parkinglot.models.*;
import com.parkinglot.strategy.NearestSpotStrategy;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Setup spots
        List<ParkingSpot> floorOneSpots = new ArrayList<>();
        floorOneSpots.add(new ParkingSpot("F1-S1", VehicleType.TWO_WHEELER));
        floorOneSpots.add(new ParkingSpot("F1-S2", VehicleType.TWO_WHEELER));
        floorOneSpots.add(new ParkingSpot("F1-S3", VehicleType.FOUR_WHEELER));

        ParkingFloor floor1 = new ParkingFloor("F1", floorOneSpots);
        ParkingLot lot = ParkingLot.getInstance(List.of(floor1), new NearestSpotStrategy());

        // Park vehicles
        Vehicle bike = new Vehicle("TS09AB1234", VehicleType.TWO_WHEELER);
        Vehicle car = new Vehicle("TS10CD5678", VehicleType.FOUR_WHEELER);

        Ticket t1 = lot.parkVehicle(bike);
        Ticket t2 = lot.parkVehicle(car);

        // Unpark
        lot.unparkVehicle(t1.getTicketId());
        lot.unparkVehicle(t2.getTicketId());
    }
}
