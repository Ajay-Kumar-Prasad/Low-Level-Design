package parking;

import vehicle.Vehicle;
import java.util.Map;
import java.util.HashMap;
import java.util.Collections;

public class ParkingFloor {

    private final int floorNumber;
    private final Map<String, ParkingSpot> spots;

    public ParkingFloor(int floorNumber) {

        if (floorNumber <= 0) {
            throw new IllegalArgumentException(
                "Floor number must be positive"
            );
        }

        this.floorNumber = floorNumber;
        this.spots = new HashMap<>();
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public synchronized void addSpot(ParkingSpot parkingSpot) {

        if (parkingSpot == null) {
            throw new IllegalArgumentException(
                "Parking spot cannot be null"
            );
        }

        String spotId = parkingSpot.getSpotId();

        if (spots.containsKey(spotId)) {
            throw new IllegalStateException(
                "Parking spot already exists: " + spotId
            );
        }

        spots.put(spotId, parkingSpot);
    }

    public synchronized ParkingSpot findAvailableSpot(Vehicle vehicle) {

        if (vehicle == null) {
            throw new IllegalArgumentException(
                "Vehicle cannot be null"
            );
        }

        for (ParkingSpot spot : spots.values()) {

            if (spot.isAvailable() &&
                ParkingRules.isCompatible(
                    vehicle.getVehicleType(),
                    spot.getSpotType()
                )) {

                return spot;
            }
        }

        return null;
    }

    public synchronized int getAvailableSpotCount() {

        int count = 0;

        for (ParkingSpot spot : spots.values()) {
            if (spot.isAvailable()) {
                count++;
            }
        }

        return count;
    }

    public synchronized Map<String, ParkingSpot> getSpots() {
        return Collections.unmodifiableMap(
            new HashMap<>(spots)
        );
    }
}
