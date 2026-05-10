package com.parkinglot.models;

import com.parkinglot.enums.VehicleType;
import com.parkinglot.strategy.SpotAssignmentStrategy;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParkingLot {
    private static ParkingLot instance;
    private List<ParkingFloor> floors;
    private SpotAssignmentStrategy strategy;
    private Map<String, Ticket> activeTickets;
    private int ticketCounter = 0;

    private ParkingLot(List<ParkingFloor> floors, SpotAssignmentStrategy strategy) {
        this.floors = floors;
        this.strategy = strategy;
        this.activeTickets = new HashMap<>();
    }

    public static ParkingLot getInstance(List<ParkingFloor> floors, SpotAssignmentStrategy strategy) {
        if(instance==null){
            instance = new ParkingLot(floors, strategy);
        }
        return instance;
    }

    public Ticket parkVehicle(Vehicle vehicle){
        for(ParkingFloor floor : floors) {
            ParkingSpot spot = strategy.findSpot(floor.getSpots(), vehicle.getType());
            if(spot!=null) {
                spot.park(vehicle);
                String ticketId = "TKT-" + (++ticketCounter);
                Ticket ticket = new Ticket(ticketId, spot, vehicle);
                activeTickets.put(ticketId, ticket);
                System.out.println("Parked! Ticket: " + ticketId + ", Spot: " + spot.getSpotId());
                return ticket;
            }
        }
        System.out.println("Lot is full for vehicle type: " + vehicle.getType());
        return null;
    }

    public double unparkVehicle(String ticketId) {
        Ticket ticket = activeTickets.get(ticketId);
        if (ticket == null) {
            System.out.println("Invalid ticket");
            return 0;
        }
        ticket.getSpot().vacate();
        activeTickets.remove(ticketId);

        long minutes = java.time.Duration.between(ticket.getEntryTime(), LocalDateTime.now()).toMinutes();
        double fee = calculateFee(minutes, ticket.getVehicle().getType());
        System.out.println("Fee for ticket " + ticketId + ": ₹" + fee);
        return fee;
    }

    private double calculateFee(long minutes, VehicleType type) {
        double ratePerHour = (type == VehicleType.TWO_WHEELER) ? 20.0 : 40.0;
        return Math.max(1, Math.ceil(minutes / 60.0)) * ratePerHour;
    }
}
