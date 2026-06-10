package com.aviraj.parkinglot.strategy;

import com.aviraj.parkinglot.models.Ticket;

import java.time.Duration;
import java.time.LocalDateTime;

public class NormalFeeCalculator implements FeeCalculator{
    private final Ticket ticket;
    private final double feePerHr;

    public NormalFeeCalculator(Ticket ticket, double feePerHr){
        this.ticket = ticket;
        this.feePerHr = feePerHr;
    }

    @Override
    public double getFee() {
        long totalParkedHr = Duration.between(ticket.getEntryTime(), LocalDateTime.now()).toHours();
        double totalFee = (totalParkedHr+1) * feePerHr; //(for demo purpose added 1 in hr to show fare as same time entry and exit)
        System.out.println("total fee for vehicleNumber: " + ticket.getVehicle().getLicensePlate() + " is "+ totalFee);
        return totalFee;
    }
}
