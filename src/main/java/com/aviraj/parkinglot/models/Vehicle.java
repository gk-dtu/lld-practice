package com.aviraj.parkinglot.models;

import com.aviraj.parkinglot.enums.SpotType;
import com.aviraj.parkinglot.enums.VehicleType;

public class Vehicle {
    String licensePlate;
    VehicleType vehicleType;

    public Vehicle(String licensePlate, VehicleType vehicleType) {
        this.licensePlate = licensePlate;
        this.vehicleType = vehicleType;
    }

    public SpotType getCompatibleSpotType(){
        return switch (vehicleType){
            case BIKE -> SpotType.SMALL;
            case CAR -> SpotType.MEDIUM;
            case TRUCK -> SpotType.LARGE;
        };
    }

    public String getLicensePlate() {
        return licensePlate;
    }
}