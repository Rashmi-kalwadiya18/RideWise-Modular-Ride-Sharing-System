# RideWise — What This System Is Supposed To Do

RideWise is a small ride-sharing simulation (similar to Uber or Ola) built to demonstrate how to think about Low-Level Design in Java. The primary goal is not to become a real app, but to showcase design decisions, object modeling, lifecycle states, and strategy-based behavior.

## What the System Allows

The system allows a user running the console program to:

1. Add Riders
2. Add Drivers
3. View which drivers are currently available
4. Request a ride for a specific rider
5. Start the ride (just like when a driver picks up the rider)
6. Complete the ride (calculate fare and release driver)
7. View all rides that have ever existed (active or completed)

This flow is intentionally chosen because it matches the mental model of how ride platforms operate.

## Why it Works This Way

The design splits responsibilities:

- Riders ask for rides
- Drivers provide supply
- The system decides which driver should serve the request
- The fare is computed once the trip ends

This allows separation between **matching**, **pricing**, and **lifecycle**, which are three key behaviors of a ride-hailing system.

## When the System Chooses Different Strategies

An interesting requirement is that RideWise changes its behavior depending on the time of day.

During peak hours (morning office hours 8–11, evening office hours 17–21):
- It prefers the least-active driver (to distribute earnings more fairly)

During non-peak hours:
- It prefers the nearest driver (to minimize wait time)

This shows how business policies influence system design.

## Fare Calculation

Similarly, pricing is also strategy-based:
- Peak hours apply peak pricing
- Normal hours use normal pricing

This demonstrates variability without changing the system core.

## Assumptions (Kept Simple on Purpose)

- No real maps or GPS
- Locations are just (x,y) coordinates
- Payments and ratings are skipped
- No cancellation flow
- No authentication
- No concurrency between riders and drivers

These assumptions keep complexity under control while still proving the LLD concepts.
