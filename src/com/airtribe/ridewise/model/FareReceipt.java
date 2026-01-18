package com.airtribe.ridewise.model;

import java.time.LocalDateTime;

public class FareReceipt {
    private Ride rideId;
    private double amount;
    private LocalDateTime generatedAt;

    public FareReceipt(Ride rideId, double amount,  LocalDateTime generatedAt)
    {
        this.rideId = rideId;
        this.amount = amount;
        this.generatedAt = generatedAt;
    }
    public Ride getRideId()
    {
        return rideId;
    }
    public double getAmount() {
        return amount;
    }
    public LocalDateTime getGeneratedAt() {
        return generatedAt;
    }


    @Override
    public String toString()
    {
        return "Fare for Ride Id="+rideId+", amount="+amount+", generatedAt="+generatedAt;
    }
}
