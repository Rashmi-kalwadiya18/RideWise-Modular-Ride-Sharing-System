package com.airtribe.ridewise.Main;

import com.airtribe.ridewise.model.*;
import com.airtribe.ridewise.service.*;
import com.airtribe.ridewise.strategy.DeafaultFareStrategy;
import com.airtribe.ridewise.exception.NoDriverAvailableException;
import com.airtribe.ridewise.strategy.FareStrategy;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        DriverService driverService = new DriverService();
        RiderService riderService = new RiderService();

        FareStrategy fareStrategy = new DeafaultFareStrategy();
        RideService rideService = new RideService(driverService, fareStrategy);

        Map<String, Ride> activeRides = new HashMap<>();

        while (true) {

            System.out.println("\n=== RideWise Console ===");
            System.out.println("1. Add Rider");
            System.out.println("2. Add Driver");
            System.out.println("3. View Available Drivers");
            System.out.println("4. Request Ride");
            System.out.println("5. Start Ride");
            System.out.println("6. Complete Ride");
            System.out.println("7. View Rides");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            int choice;
            while (true) {
                if (!scanner.hasNextInt()) {
                    System.out.println("Invalid choice. Enter a number from the menu.");
                    scanner.nextLine();
                    continue;
                }
                choice = scanner.nextInt();
                scanner.nextLine();
                break;
            } // consume newline

            switch (choice) {

                case 1: // Add Rider
                    System.out.print("Enter Rider Name: ");
                    String riderName = scanner.nextLine();
                    System.out.print("Enter Location X: ");
                    double rx = scanner.nextDouble();
                    System.out.print("Enter Location Y: ");
                    double ry = scanner.nextDouble();
                    scanner.nextLine();

                    Rider rider = riderService.registerRider(riderName, new Location(rx, ry));
                    System.out.println("Rider Registered -> ID: " + rider.getId());
                    break;

                case 2: // Add Driver
                    System.out.print("Enter Driver Name: ");
                    String driverName = scanner.nextLine();

                    System.out.println("Vehicle Type: 1.BIKE  2.AUTO  3.CAR");
                    int v = scanner.nextInt();
                    VehicleType type = (v == 1 ? VehicleType.BIKE : (v == 2 ? VehicleType.AUTO : VehicleType.CAR));

                    System.out.print("Enter Location X: ");
                    double dx = scanner.nextDouble();
                    System.out.print("Enter Location Y: ");
                    double dy = scanner.nextDouble();
                    scanner.nextLine();

                    Driver driver = driverService.registerDriver(driverName, type, new Location(dx, dy));
                    System.out.println("Driver Registered -> ID: " + driver.getId() + " | " + type);
                    break;

                case 3: // View Available Drivers
                    List<Driver> available = driverService.getAllAvailableDrivers();

                    if (available.isEmpty()) {
                        System.out.println("No available drivers currently.");
                    } else {
                        System.out.println("\nAvailable Drivers:");
                        for (Driver d : available) {
                            System.out.println(d.getId() + " | "
                                    + d.getName() + " | "
                                    + d.getVehicleType() + " | "
                                    + "available=" + d.isAvailable());
                        }
                    }
                    break;

                case 4: // Request Ride
                    System.out.print("Enter Rider ID: ");
                    String rid = scanner.nextLine();

                    Rider reqRider = riderService.getRider(rid);
                    if (reqRider == null) {
                        System.out.println("Invalid Rider ID.");
                        break;
                    }

                    System.out.print("Enter Distance (KM): ");
                    double dist = scanner.nextDouble();

                    System.out.println("Vehicle Type: 1.BIKE  2.AUTO  3.CAR");
                    int vt = scanner.nextInt();
                    VehicleType vType = (vt == 1 ? VehicleType.BIKE : (vt == 2 ? VehicleType.AUTO : VehicleType.CAR));
                    scanner.nextLine();

                    try {
                        Ride rideRequest = rideService.requestRide(reqRider, dist, vType);
                        activeRides.put(rideRequest.getId(), rideRequest);

                        System.out.println("\nRide Assigned!");
                        System.out.println("Ride ID: " + rideRequest.getId());
                        System.out.println("Driver: " + rideRequest.getDriver().getName());
                        System.out.println("Vehicle: " + rideRequest.getVehicleType());
                        System.out.println("Status: " + rideRequest.getStatus());

                    } catch (NoDriverAvailableException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 5: // Start Ride
                    System.out.print("Enter Ride ID: ");
                    String startId = scanner.nextLine();

                    Ride rideToStart = activeRides.get(startId);
                    if (rideToStart == null) {
                        System.out.println("Invalid Ride ID.");
                        break;
                    }

                    if (rideToStart.getStatus() != RideStatus.ASSIGNED) {
                        System.out.println("Ride is not in ASSIGNED state.");
                        break;
                    }

                    rideToStart.setStatus(RideStatus.IN_PROGRESS);
                    System.out.println("Ride Started! Status: " + rideToStart.getStatus());
                    break;

                case 6: // Complete Ride
                    System.out.print("Enter Ride ID: ");
                    String rideId = scanner.nextLine();

                    Ride rideToComplete = activeRides.get(rideId);
                    if (rideToComplete == null) {
                        System.out.println("Invalid Ride ID.");
                        break;
                    }

                    FareReceipt receipt = rideService.completeRide(rideToComplete);

                    System.out.println("\nRide Completed!");
                    System.out.println("Driver: " + rideToComplete.getDriver().getName());
                    System.out.println("Fare: " + receipt.getAmount());
                    System.out.println("Status: " + rideToComplete.getStatus());
                    System.out.println("Generated At: " + receipt.getGeneratedAt());

                    activeRides.remove(rideId);
                    break;

                case 7: // View Rides (Both Active & Completed)
                    List<Ride> all = rideService.getAllRides();
                    if (all.isEmpty()) {
                        System.out.println("No rides recorded.");
                        break;
                    }

                    System.out.println("\nRides:");
                    for (Ride rr : all) {
                        System.out.println(rr.getId() + " | "
                                + rr.getStatus() + " | Driver: "
                                + rr.getDriver().getName());
                    }
                    break;

                case 0:
                    System.out.println("Exiting RideWise...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
