package parking;

import vehicle.Vehicle;
import java.util.*;

public class LowestFloorFirstStrategy implements ParkingStrategy {

    @Override
    public ParkingSpot findSpot(ParkingLot parkingLot, Vehicle vehicle) {

        // Get all floors
        List<ParkingFloor> floors = new ArrayList<>(
            parkingLot.getFloors().values()
        );

        // Sort floors in ascending order
        floors.sort(
            Comparator.comparingInt(ParkingFloor::getFloorNumber)
        );

        // Find the first available compatible spot
        for (ParkingFloor floor : floors) {

            ParkingSpot spot = floor.findAvailableSpot(vehicle);

            if (spot != null) {
                return spot;
            }
        }

        return null;
    }
}
