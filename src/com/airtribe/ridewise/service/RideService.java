package com.airtribe.ridewise.service;


import com.airtribe.ridewise.exception.NoDriverAvailableException;
import com.airtribe.ridewise.model.*;
import com.airtribe.ridewise.strategy.*;
import com.airtribe.ridewise.util.IdGenerator;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.airtribe.ridewise.util.IdGenerator.generateRideId;


public class RideService{

    private final DriverService driverService;

    private final FareStrategy fareStrategy;

    private final Map<String, Ride> rides = new HashMap<>();

    public RideService(DriverService driverService, FareStrategy fareStrategy) {
        this.driverService = driverService;

        this.fareStrategy = fareStrategy;

    }

    public Ride requestRide(Rider rider, double distance, VehicleType vehicleType)
            throws NoDriverAvailableException {

        List<Driver> available = driverService.getAllAvailableDrivers();
        if (available.isEmpty()) {
            throw new NoDriverAvailableException("No drivers available at the moment.");
        }

//        System.out.println("Available Drivers:");
//        for (Driver d : available) {
//            System.out.println(d.getName() + " | " + d.getVehicleType() + " | avail=" + d.isAvailable());
//        }


        List<Driver> filtered = new ArrayList<>();
        for (Driver d : available) {
            if (d.getVehicleType() == vehicleType) {
                filtered.add(d);
            }
        }

        if (filtered.isEmpty()) {
            throw new NoDriverAvailableException("No drivers for vehicle: " + vehicleType);
        }

        //System.out.println("Filtered Drivers (Vehicle=" + vehicleType + "): " + filtered.size());


        RideMatchingStrategy strategy = chooseStrategyBasedOnTime();
        Driver chosenDriver = strategy.findDriver(rider, filtered);
        //System.out.println("Strategy: " + strategy.getClass().getSimpleName());

        if (chosenDriver == null) {
            throw new NoDriverAvailableException("No matched driver");
        }

        Ride ride = new Ride(
                IdGenerator.generateRideId(),
                rider,
                chosenDriver,
                distance,
                vehicleType
        );

        ride.setStatus(RideStatus.ASSIGNED);
        chosenDriver.setAvailable(false);
        rides.put(ride.getId(), ride);

        return ride;
    }


    private RideMatchingStrategy chooseStrategyBasedOnTime() {
        int hour = LocalTime.now().getHour();
        System.out.println("Current Time: " + hour);
        if ((hour >= 8 && hour <= 11) || (hour >= 17 && hour <= 21)) {
            System.out.println("Peak Hours -> Using LeastActiveDriverStrategy");
            return new LeastActiveDriverStrategy();
        }
        System.out.println("Non-Peak Hours -> Using NearestDriverStrategy");
        return new NearestDriverStrategy();
    }

    public double calculateFare(Ride ride) {
        return fareStrategy.calculateFare(ride);
    }

    private boolean isPeakHour() {
        int hour = LocalTime.now().getHour();
        return (hour >= 8 && hour <= 11) || (hour >= 17 && hour <= 21);
    }


    public FareReceipt completeRide(Ride ride) {

        FareStrategy strategy = isPeakHour()
                ? new PeakHourFareStrategy()
                : new DeafaultFareStrategy();

        double fare = fareStrategy.calculateFare(ride);

        ride.setStatus(RideStatus.COMPLETED);

        Driver driver = ride.getDriver();
        driver.setAvailable(true);
        driver.incrementRidesCompleted();

        FareReceipt receipt = new FareReceipt(
                ride,
                fare,
                LocalDateTime.now()
        );

        ride.setFare(receipt);

        return receipt;
    }
    public List<Ride> getAllRides() {
        return new ArrayList<>(rides.values());
    }

    public Ride getRideById(String id) {
        return rides.get(id);
    }
}







