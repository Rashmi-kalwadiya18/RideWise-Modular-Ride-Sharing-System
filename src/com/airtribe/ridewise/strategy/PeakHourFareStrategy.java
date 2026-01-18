package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.model.Ride;

public class PeakHourFareStrategy implements FareStrategy {

    private final FareStrategy baseStrategy = new DeafaultFareStrategy();
    private static final double SURGE = 1.5;

    @Override
    public double calculateFare(Ride ride) {

        double baseFare = baseStrategy.calculateFare(ride);
        return baseFare * SURGE;
    }
}
