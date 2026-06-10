package com.aviraj.parkinglot.models;
import java.time.LocalDateTime;

public class Ticket {
    private final int tickerId;
    private final Vehicle vehicle;
    private final Floor floor;
    private final ParkingSpot spot;
    private final LocalDateTime entryTime;

    public Ticket(int tickerId, Vehicle vehicle, Floor floor, ParkingSpot spot){
        this.tickerId = tickerId;
        this.vehicle = vehicle;
        this.floor = floor;
        this.spot = spot;
        this.entryTime = LocalDateTime.now();
    }

    public int getTicketId(){
        return this.tickerId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public Floor getFloor() {
        return floor;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public ParkingSpot getSpot() {
        return spot;
    }
}
