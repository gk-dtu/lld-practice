package com.aviraj.parkinglot;

import com.aviraj.parkinglot.enums.SpotType;
import com.aviraj.parkinglot.enums.VehicleType;
import com.aviraj.parkinglot.models.Floor;
import com.aviraj.parkinglot.models.ParkingSpot;
import com.aviraj.parkinglot.models.Ticket;
import com.aviraj.parkinglot.models.Vehicle;
import com.aviraj.parkinglot.strategy.NormalFeeCalculator;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class ParkingLotDemo {

    public static void run(){
        ParkingLot parkingLot = ParkingLot.getInstance();
        final AtomicInteger spotCounter = new AtomicInteger(0);
        final AtomicInteger floorCounter = new AtomicInteger(0);

        List<ParkingSpot> spots1 = new ArrayList<>();
        List<ParkingSpot> spots2 = new ArrayList<>();
        ParkingSpot parkingSpot1 = new ParkingSpot(spotCounter.incrementAndGet(), SpotType.SMALL, false);
        ParkingSpot parkingSpot2 = new ParkingSpot(spotCounter.incrementAndGet(), SpotType.MEDIUM, false);
        ParkingSpot parkingSpot3 = new ParkingSpot(spotCounter.incrementAndGet(), SpotType.LARGE, false);
        ParkingSpot parkingSpot4 = new ParkingSpot(spotCounter.incrementAndGet(), SpotType.MEDIUM, false);
        ParkingSpot parkingSpot5 = new ParkingSpot(spotCounter.incrementAndGet(), SpotType.LARGE, false);
        spots1.add(parkingSpot1);
        spots1.add(parkingSpot2);
        spots1.add(parkingSpot3);
        spots2.add(parkingSpot4);
        spots2.add(parkingSpot5);

        Floor floor1 = new Floor(floorCounter.incrementAndGet(), spots1);
        Floor floor2 = new Floor(floorCounter.incrementAndGet(), spots2);
        parkingLot.addFloor(floor1);
        parkingLot.addFloor(floor2);

        Vehicle vehicle1 = new Vehicle("DL14CC0001", VehicleType.CAR);
        Vehicle vehicle2 = new Vehicle("DL14CC0002", VehicleType.CAR);
        Vehicle vehicle3 = new Vehicle("DL14CC0021", VehicleType.BIKE);

        Ticket ticket = parkingLot.park(vehicle1);
        System.out.println("Ticket for parking vehicle: " + ticket.getVehicle().getLicensePlate());

        double fare = parkingLot.unpark(ticket, new NormalFeeCalculator(ticket, 100));
        System.out.println("total fare for vehicle: " + ticket.getVehicle().getLicensePlate() + " is " + fare);




    }
}
