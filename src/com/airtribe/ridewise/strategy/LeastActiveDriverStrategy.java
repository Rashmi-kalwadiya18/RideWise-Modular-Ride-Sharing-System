package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.exception.NoDriverAvailableException;
import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.Rider;

import java.util.List;

public class LeastActiveDriverStrategy implements RideMatchingStrategy{

    @Override
    public Driver findDriver(Rider rider, List<Driver> drivers) throws NoDriverAvailableException {

        if (drivers.isEmpty()) {
            throw new NoDriverAvailableException("No drivers for least active match.");
        }

        Driver leastActiveDriver = drivers.getFirst();
        int minimumRidesCompleted = Integer.MAX_VALUE;


        for(Driver driver: drivers)
        {
            int completedRides = driver.getRidesCompleted();

            if(completedRides < minimumRidesCompleted)
            {
                minimumRidesCompleted = completedRides;
                leastActiveDriver = driver;
            }
        }
        return leastActiveDriver;
    }
}
