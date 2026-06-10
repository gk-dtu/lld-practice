package com.aviraj.parkinglot;

import com.aviraj.parkinglot.enums.SpotType;
import com.aviraj.parkinglot.models.Floor;
import com.aviraj.parkinglot.models.ParkingSpot;
import com.aviraj.parkinglot.models.Ticket;
import com.aviraj.parkinglot.models.Vehicle;
import com.aviraj.parkinglot.strategy.FeeCalculator;
import com.aviraj.parkinglot.strategy.NormalFeeCalculator;

import java.util.List;

public class ParkingLot {
    public static ParkingLot instance;
    private List<Floor> floors;
    private Floor avilableFloor = null;

    private ParkingLot(){}

    public static ParkingLot getInstance(){
        if(instance ==null){
            instance = new ParkingLot();
        }
        return instance;
    }

    public void setFloors(List<Floor> floors) {
        this.floors = floors;
    }
    public void addFloor(Floor floor){
        this.floors.add(floor);
    }

    public Ticket park(Vehicle vehicle){
        SpotType spotType = vehicle.getCompatibleSpotType();
        ParkingSpot spot;
        try {
             spot = getParkingSpot(spotType);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        spot.Occupy();
        return new Ticket(1, vehicle, avilableFloor, spot);
    }

    private ParkingSpot getParkingSpot(SpotType spotType) throws Exception {
        for(Floor floor: floors){
            try {
                avilableFloor = floor;
                return floor.getAvailableSpots(spotType);
            } catch (Exception e) {
                System.out.println("error message: " + e.getMessage());
            }
        }

        throw new Exception("spot full can't park");
    }

    public double unpark(Ticket ticket, FeeCalculator feeCalculator){
        ParkingSpot spot = ticket.getSpot();
        //FeeCalculator feeCalculator= new NormalFeeCalculator(ticket, 100);
        double fare = feeCalculator.getFee();
        spot.free();
        return fare;
    }
}
