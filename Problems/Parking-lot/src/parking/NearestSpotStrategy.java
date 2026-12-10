package parking;

import vehicle.Vehicle;
import java.util.*;

public class NearestSpotStrategy implements ParkingStrategy {

    @Override
    public ParkingSpot findSpot(ParkingLot parkingLot, Vehicle vehicle) {

        List<ParkingFloor> floors = new ArrayList<>(
            parkingLot.getFloors().values()
        );

        // Same floor ordering
        floors.sort(
            Comparator.comparingInt(ParkingFloor::getFloorNumber)
        );

        for (ParkingFloor floor : floors) {

            List<ParkingSpot> availableSpots = new ArrayList<>(
                floor.getSpots().values()
            );

            // Sort spots by ID
            availableSpots.sort(
                Comparator.comparing(ParkingSpot::getSpotId)
            );

            for (ParkingSpot spot : availableSpots) {

                if (spot.isAvailable() &&
                    ParkingRules.isCompatible(
                        vehicle.getVehicleType(),
                        spot.getSpotType()
                    )) {

                    return spot;
                }
            }
        }

        return null;
    }
}
