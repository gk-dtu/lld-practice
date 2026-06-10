package com.aviraj.parkinglot.models;

import com.aviraj.parkinglot.enums.SpotType;

import java.util.List;

public class Floor {
    int floorId;
    List<ParkingSpot> spots;

    public Floor(){}
    public Floor(int floorId, List<ParkingSpot>spots){
        this.floorId = floorId;
        this.spots = spots;
    }

    public ParkingSpot getAvailableSpots(SpotType spotType) throws Exception {
        for(ParkingSpot spot : spots){
           if(spot.spotType == spotType && !spot.isOccupied){
               return spot;
           }
        }
        throw new Exception("NO available slots in this floor id :" + floorId);
    }
}
