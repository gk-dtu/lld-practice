package com.aviraj.parkinglot;

import com.aviraj.parkinglot.enums.SpotType;
import com.aviraj.parkinglot.models.Floor;
import com.aviraj.parkinglot.models.ParkingSpot;
import com.aviraj.parkinglot.models.Ticket;
import com.aviraj.parkinglot.models.Vehicle;
import com.aviraj.parkinglot.strategy.FeeCalculator;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;


public class ParkingLot {

    private static class SpotAllocation {
        Floor floor;
        ParkingSpot spot;
        SpotAllocation(Floor floor, ParkingSpot spot){
            this.floor = floor;
            this.spot = spot;
        }
    }

    public static volatile ParkingLot instance;
    private List<Floor> floors;
    // using AtomicInteger for thread-safe auto-increment
    private final AtomicInteger ticketCounter = new AtomicInteger(0);

    private ParkingLot(){}

    public static ParkingLot getInstance(){
        if(instance ==null){
            synchronized (ParkingLot.class){
             if(instance==null)
                 instance = new ParkingLot();
            }
        }
        return instance;
    }

    public void setFloors(List<Floor> floors) {
        this.floors = floors;
    }
    public void addFloor(Floor floor){
        if(this.floors==null){
            this.floors = new ArrayList<>();
        }
        this.floors.add(floor);
    }

    public Ticket park(Vehicle vehicle){
        SpotType spotType = vehicle.getCompatibleSpotType();
        SpotAllocation availableSpot;
        synchronized (this){  //atomic find and occupy the spot
            try {
                availableSpot = getParkingSpot(spotType);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            availableSpot.spot.occupy();
        }
        return new Ticket(ticketCounter.incrementAndGet(), vehicle, availableSpot.floor, availableSpot.spot);
    }

    public double unpark(Ticket ticket, FeeCalculator feeCalculator){
        ParkingSpot spot = ticket.getSpot();
        //FeeCalculator feeCalculator= new NormalFeeCalculator(ticket, 100);
        double fare = feeCalculator.getFee();
        spot.free();
        return fare;
    }

    private SpotAllocation getParkingSpot(SpotType spotType) throws Exception {
        for(Floor floor: floors){
            try {
                ParkingSpot availableSpot = floor.getAvailableSpots(spotType);
                return new SpotAllocation(floor, availableSpot);
            } catch (Exception e) {
                System.out.println("error message: " + e.getMessage());
            }
        }

        throw new Exception("spot full can't park");
    }

}
