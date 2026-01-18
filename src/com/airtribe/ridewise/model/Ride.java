package com.airtribe.ridewise.model;



public class Ride {

    private String id;
    private Rider rider;
    private Driver driver;
    private double distance;
    private RideStatus status;
    private FareReceipt fare;
    private VehicleType vehicleType;


    public Ride(String id, Rider rider,Driver driver, double distance, VehicleType vehicleType)
    {
        this.id = id;
        this.rider = rider;
        this.driver = driver;
        this.status= RideStatus.REQUESTED;
        this.vehicleType = vehicleType;
        this.distance = distance;


    }



    public String getId()
    {
        return id;
    }

    public Rider getRider()
    {
        return rider;
    }

    public Driver getDriver() {
        return driver;
    }

    public RideStatus getStatus() {
        return status;
    }

    public double getDistance() {
        return distance;
    }
    public FareReceipt getFare() {
        return fare;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public void setStatus(RideStatus status) {
        this.status = status;
    }

    public void setFare(FareReceipt fare) {
        this.fare = fare;
    }
    public void setDistance(double distance) {
        this.distance = distance;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    @Override
    public String toString()
    {
        return "Ride[id=" + id + ", rider=" + rider + ", driver=" + driver + ", distance=" + distance + ","+ status+"]";
    }



}
