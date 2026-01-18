package com.airtribe.ridewise.util;

public class IdGenerator {
    private static long riderCounter = 1;
    private static long driverCounter = 1;
    private static long rideCounter = 1;

    public static String generateRiderId() {
        return "R-" + riderCounter++;
    }

    public static String generateDriverId() {
        return "D-" + driverCounter++;
    }

    public static String generateRideId() {
        return "RIDE-" + rideCounter++;
    }
}
