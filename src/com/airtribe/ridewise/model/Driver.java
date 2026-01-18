package com.airtribe.ridewise.model;

import com.airtribe.ridewise.util.IdGenerator;

public class Driver {

    private final Location currentLocation;
    private String id;
    private String name;
    private Location currentlocation;
    private boolean available;
    private VehicleType vehicletype;
    private int ridesCompleted=0;

    public Driver(String id, String name, VehicleType vehicleType, Location currentLocation) {
        this.id = id;
        this.name = name;
        this.vehicletype = vehicleType;
        this.currentLocation = currentLocation;
        this.available = true;      // driver starts available
        this.ridesCompleted = 0;    // no rides completed initially
    }

    public String getName()
    {
        return name;
    }
    public String getId()
    {
        return id;
    }

    public Location getCurrentlocation()
        {
        return currentlocation;
        }

    public boolean isAvailable() {
        return available;
    }

    public VehicleType getVehicleType()
    {
        return vehicletype;
    }
    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void setCurrentLocation(Location currentlocation) {
        this.currentlocation = currentlocation;
    }


    public int getRidesCompleted() {
            return ridesCompleted;
    }

    public void incrementRidesCompleted()
    {
        ridesCompleted++;
    }

    @Override
    public String toString()
    {
        return "Driver[id=" + id + ", name=" + name + ", location=" + currentlocation + ", available=" + available + "]";
    }
}
