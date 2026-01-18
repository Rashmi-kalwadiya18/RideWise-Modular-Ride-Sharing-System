package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.model.Ride;
import com.airtribe.ridewise.model.VehicleType;

public class DeafaultFareStrategy implements FareStrategy{

    @Override
    public double calculateFare(Ride ride) {

        double distance= ride.getDistance();
        VehicleType vehicleType = ride.getVehicleType();
        double rate= getFareRateForVehicleType(vehicleType);
        return distance * rate;
    }

    public double getFareRateForVehicleType(VehicleType vehicleType)
    {
        return switch (vehicleType) {
            case BIKE -> 5;
            case CAR -> 15;
            case AUTO -> 10;
        };
    }



}
