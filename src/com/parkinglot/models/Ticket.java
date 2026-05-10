package com.parkinglot.models;

import java.time.LocalDateTime;

public class Ticket {
    private String ticketId;
    private ParkingSpot spot;
    private Vehicle vehicle;
    private LocalDateTime entryTime;

    public Ticket(String ticketId, ParkingSpot spot, Vehicle vehicle){
        this.entryTime = LocalDateTime.now();
        this.ticketId = ticketId;
        this.spot = spot;
        this.vehicle = vehicle;
    }

    public ParkingSpot getSpot() {
        return spot;
    }

    public String getTicketId() {
        return ticketId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }
}
