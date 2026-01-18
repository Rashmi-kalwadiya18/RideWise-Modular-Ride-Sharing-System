package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.exception.NoDriverAvailableException;
import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.Location;
import com.airtribe.ridewise.model.Rider;

import java.util.List;

public class NearestDriverStrategy implements RideMatchingStrategy {

    @Override
    public Driver findDriver(Rider rider, List<Driver> drivers) throws NoDriverAvailableException {

        if (drivers.isEmpty()) {
            throw new NoDriverAvailableException("There is no Driver available nearby");
        }

        Driver nearestDriver = null;
        double minDistance = Double.MAX_VALUE;

        for (Driver driver : drivers) {

            Location driverLoc = driver.getCurrentlocation();
            if (driverLoc == null) {
                continue; // skip invalid drivers
            }

            double distance = rider.getLocation().distanceFromOneToAnother(driverLoc);

            if (distance < minDistance) {
                minDistance = distance;
                nearestDriver = driver;
            }
        }

        if (nearestDriver == null) {
            throw new NoDriverAvailableException("No drivers with valid locations.");
        }

        return nearestDriver;
    }
}
