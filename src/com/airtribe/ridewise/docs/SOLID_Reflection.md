# RideWise — How It Relates to SOLID

This project is a small example but touches SOLID well.

## Single Responsibility (S)

Each piece has one reason to change:

- DriverService deals only with drivers
- RiderService deals only with riders
- RideService coordinates the lifecycle
- Strategies decide matching or fare

By splitting, we avoid a “God class”.

## Open / Closed (O)

If we want:
- new pricing strategy (e.g., festival surge)
- new matching strategy (e.g., highest-rated driver)
- new vehicle types
- new lifecycle rules

We don’t touch RideService.  
We just add a new class that implements the same interface.  
That is the essence of being “open for extension, closed for modification”.

## Liskov Substitution (L)

Any matching strategy should work anywhere `RideMatchingStrategy` is expected.
Same for `FareStrategy`.

This tells us polymorphism is used correctly.

## Interface Segregation (I)

We didn’t force any class to implement methods it doesn’t need.
Matching strategies know nothing about fares.
Fare strategies know nothing about drivers.

This is exactly what ISP encourages.

## Dependency Inversion (D)

We construct the system like:

```
RideService(driverService, fareStrategy)
```

RideService depends on the `FareStrategy` abstraction rather than a concrete implementation.
Policymakers create strategies, not the service itself.

This allows Main.java to act as our “composition root”.

## Conclusion for SOLID

Even though the project is console-based and small, it demonstrates that thinking about maintainability helps create clean code, even without frameworks or databases.
