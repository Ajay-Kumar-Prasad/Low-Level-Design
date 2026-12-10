package parking;

import vehicle.Vehicle;

public interface ParkingStrategy {

    ParkingSpot findSpot(ParkingLot parkingLot, Vehicle vehicle);
}