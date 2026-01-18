package com.airtribe.ridewise.service;

import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.Location;
import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.model.VehicleType;
import com.airtribe.ridewise.util.IdGenerator;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DriverService {

    private Map<String, Driver> drivers= new HashMap<>();

    public Driver registerDriver(String name, VehicleType type, Location location) {
        String id = IdGenerator.generateDriverId();
        Driver driver = new Driver(id, name, type, location);
        drivers.put(id, driver);
        return driver;
    }


    public Driver getDriver(String id)
    {
        return drivers.get(id);
    }

    public void updateAvailability(String id, boolean available)
    {
        Driver driver=  drivers.get(id);

        if(driver!=null)
        {
            driver.setAvailable(available);
        }
    }


    public void updateLocation(String id, Location location)
    {
        Driver driver= drivers.get(id);
        if(driver!=null)
        {
            driver.setCurrentLocation(location);
        }
    }

    public List<Driver> getAllAvailableDrivers()
    {
        List<Driver> availableDrivers= new ArrayList<>();
        for(Driver driver:drivers.values()) {
           if(driver.isAvailable())
            availableDrivers.add(driver);
        }
        return availableDrivers;
    }


}
