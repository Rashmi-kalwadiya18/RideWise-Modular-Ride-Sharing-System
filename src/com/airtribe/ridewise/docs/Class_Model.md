# RideWise — What the Main Classes Represent

This section explains the system as if we were explaining the world of RideWise.

## Riders and Drivers (The Core People)

There are two kinds of humans in RideWise:

- A Rider wants a ride from point A to point B.
- A Driver offers rides and makes money doing so.

Both have a name and a location.
Only drivers have a vehicle type and availability.

## Vehicles

Drivers can drive:
- BIKE
- AUTO
- CAR

When a rider requests a ride, they specify which vehicle they want, and the system filters out drivers that don't match.

## Rides (The Transaction)

A Ride connects one Rider to one Driver for one trip.

A Ride has a lifecycle:

```
REQUESTED → ASSIGNED → IN_PROGRESS → COMPLETED
```

This mirrors real ride-hailing behavior.

A Ride also stores:
- distance
- vehicle type (requested by Rider)
- driver assigned
- final fare (generated at the end)

## Services (The “Managers” of the System)

To keep the code clean, we don’t let models do too much.  
Services handle business logic:

- RiderService registers and stores Riders.
- DriverService registers and manages Drivers.
- RideService matches drivers, applies strategies, handles lifecycle and pricing.

Main.java acts as the “UI layer” — it does not contain logic, only commands.

## Strategies (Pluggable Behaviours)

Two separate strategies exist:

1. **Matching Strategy**
    - Decides which driver serves a ride request
    - Changes based on peak or non-peak hours

2. **Fare Strategy**
    - Decides how much the rider pays at completion
    - Also influenced by peak or non-peak hours

These strategies are independent and swappable.

## Why This Model Works

This design shows real LLD ideas:
- Entities represent real-world nouns
- Services represent actions on those nouns
- Strategies show policies that may differ
- State machine shows time and progression
