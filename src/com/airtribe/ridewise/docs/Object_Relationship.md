# RideWise — How Objects Relate to Each Other

Understanding RideWise means understanding how objects interact.

## Who Depends on Whom?

- A Rider depends on RideService to request a ride.
- A Driver is chosen and managed by the system, not the rider.
- RideService depends on DriverService to fetch available drivers.
- RideService depends on strategies to pick drivers and compute fares.

That means RideService orchestrates rather than owns.

## How a Ride is Formed

A Ride is born when:
- a Rider requests
- a Driver is matched

Then it moves through different states until completed and paid.

Ride becomes the “binding” object between two people.

## Strategies as Policies

Drivers don’t know formulas or matching logic.
They just get used by strategies.

By separating policy from behavior, we make the system flexible and realistic.

## Object Lifetimes

Drivers and Riders live longer (registered once, reused many times).
Rides are short-lived (created per trip).

This mirrors the real world.

## Why It Feels Clean

Objects in RideWise:
- don’t try to do too much
- don’t know everything about each other
- don’t control UI
- don’t break abstraction boundaries

This is often missing in junior LLD attempts and is one reason this version feels easier to reason about.
