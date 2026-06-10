# Parking Lot — Low Level Design

A production-style Parking Lot system implemented in **pure Core Java** (no frameworks).  
Demonstrates OOP design principles, Strategy Pattern, Singleton Pattern, and thread safety.

---

## Problem Statement

Design a parking lot that:
- Supports multiple floors, each with multiple spots
- Handles three spot types: `SMALL`, `MEDIUM`, `LARGE`
- Handles three vehicle types: `BIKE`, `CAR`, `TRUCK`
- Issues a ticket on entry and calculates fare on exit
- Supports extensible fee strategies
- Is thread-safe for concurrent entry gates

---

## Class Diagram

```
ParkingLot (Singleton)
    └── List<Floor>
            └── List<ParkingSpot>
                    └── SpotType (enum)

Vehicle
    └── VehicleType (enum)
    └── getCompatibleSpotType() → SpotType

Ticket
    └── Vehicle, Floor, ParkingSpot, entryTime

FeeCalculator (interface)
    ├── NormalFeeCalculator
    └── SpecialDiscountFeeCalculator

SpotAllocation (private inner class)
    └── Floor + ParkingSpot (wrapper to avoid shared mutable state)
```

---

## Package Structure

```
src/com/aviraj/parkinglot/
├── enums/
│   ├── SpotType.java
│   └── VehicleType.java
├── models/
│   ├── Vehicle.java
│   ├── ParkingSpot.java
│   ├── Floor.java
│   └── Ticket.java
├── strategy/
│   ├── FeeCalculator.java
│   ├── NormalFeeCalculator.java
│   └── SpecialDiscountFeeCalculator.java
├── ParkingLot.java
├── ParkingLotDemo.java
└── Main.java
```

---

## Design Decisions

### 1. `ParkingSpot` as a concrete class (not abstract)
Spot behaviour is uniform — `occupy()` and `free()` work identically for all sizes.  
Spot type is captured via `SpotType` enum, making it easy to add new types without new subclasses.

### 2. Vehicle owns the spot-type mapping
`getCompatibleSpotType()` lives on `Vehicle` via a switch expression on `VehicleType`.  
When a new vehicle type is added, only `Vehicle` needs to change — no ripple effect.

### 3. Strategy Pattern for fee calculation
`FeeCalculator` is an interface injected into `unpark()`.  
Caller decides the pricing strategy — `NormalFeeCalculator` or `SpecialDiscountFeeCalculator`.  
Adding surge pricing, membership discounts, or hourly caps requires zero changes to `ParkingLot`.  
This follows the **Open/Closed Principle**.

### 4. Singleton with double-checked locking
`ParkingLot` uses `volatile` + double-checked locking to ensure thread-safe lazy initialization.  
Only one instance is created even under concurrent access from multiple entry gates.

### 5. `SpotAllocation` private inner class
Replaces a shared mutable `availableFloor` field that caused race conditions.  
`getParkingSpot()` returns a `SpotAllocation(floor, spot)` wrapper — state is local to the call, not shared.

### 6. `AtomicInteger` for ticket ID
Ensures unique, thread-safe ticket IDs across concurrent `park()` calls with no synchronization overhead.

### 7. `Ticket` is immutable
All fields are `final` and set in the constructor. Entry time is captured at construction time.  
Prevents accidental mutation after issuance.

---

## How to Run

```bash
# Compile
javac -d out $(find src -name "*.java")

# Run
java -cp out com.aviraj.parkinglot.Main
```

**Sample output:**
```
Parked: DL14CC0001 → Floor 1, Spot 2 (MEDIUM)
Total fare for DL14CC0001: ₹200.0
```

> Note: `double totalFee = (totalParkedHr+1) * feePerHr; //(for demo purpose added 1 in hr to show fare as same time entry and exit).  .

---

## Thread Safety

| Concern | Solution |
|---|---|
| Singleton instantiation | `volatile` + double-checked locking |
| Ticket ID generation | `AtomicInteger.incrementAndGet()` |
| Concurrent spot allocation | `synchronized(this)` on find + occupy |
| Shared floor state | Removed — replaced with `SpotAllocation` wrapper |

---

## Extending the System

| Change | Where |
|---|---|
| Add new vehicle type (e.g. `VAN`) | Add to `VehicleType` enum + `getCompatibleSpotType()` switch |
| Add new spot type (e.g. `EV`) | Add to `SpotType` enum |
| Add surge pricing | New `SurgeFeeCalculator implements FeeCalculator` |
| Add membership discount | New `MembershipFeeCalculator implements FeeCalculator` |
| Add handicap spots | New `SpotType.HANDICAP` + vehicle mapping |

---

## Topics Demonstrated

- OOP — encapsulation, single responsibility
- Strategy Pattern — pluggable fee calculation
- Singleton Pattern — thread-safe with double-checked locking
- Java Concurrency — `volatile`, `synchronized`, `AtomicInteger`
- Enums + switch expressions (Java 14+)
- Immutable objects (`Ticket`)
