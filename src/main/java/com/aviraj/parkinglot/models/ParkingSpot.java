package com.aviraj.parkinglot.models;

import com.aviraj.parkinglot.enums.SpotType;

public class ParkingSpot {
    int spotId;
    SpotType spotType;
    boolean isOccupied;

    public ParkingSpot(int spotId, SpotType spotType, boolean isOccupied){
        this.spotId = spotId;
        this.spotType = spotType;
        this.isOccupied = isOccupied;
    }

    public boolean occupy(){
        if(this.isOccupied){
            System.out.println("already occupied");
            return false;
        }
        this.isOccupied = true;
        return true;
    }

    public boolean free(){
        if(!this.isOccupied){
            System.out.println("already free");
            return false;
        }
        this.isOccupied = false;
        return true;
    }
}
