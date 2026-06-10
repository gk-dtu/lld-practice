package com.aviraj.parkinglot.strategy;

import com.aviraj.parkinglot.models.Ticket;

import java.time.Duration;
import java.time.LocalDateTime;

public class SpecialDiscountFeeCalculator implements FeeCalculator{
    private final Ticket ticket;
    private final int discount;
    private final double feePerHr;

    public SpecialDiscountFeeCalculator(Ticket ticket, double feePerHr, int discount){
        this.ticket = ticket;
        this.feePerHr = feePerHr;
        this.discount = discount;
    }

    @Override
    public double getFee() {
        long totalParkedHr = Duration.between(ticket.getEntryTime(), LocalDateTime.now()).toHours();
        double fare = totalParkedHr * feePerHr;
        double totalFee = fare*((double) (1-discount) /100);
        System.out.println("total fee for vehicleNumber: " + ticket.getVehicle().getLicensePlate() + " is "+ totalFee);
        return totalFee;
    }
}
