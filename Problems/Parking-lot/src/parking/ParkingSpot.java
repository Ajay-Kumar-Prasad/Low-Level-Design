package parking;

import vehicle.Vehicle;

public class ParkingSpot{

    private final String spotId;
    private final SpotType spotType;

    private Vehicle parkedVehicle;

    public ParkingSpot(String spotId, SpotType spotType){
        if (spotId == null || spotId.isBlank()) {
            throw new IllegalArgumentException(
                "Spot ID cannot be empty"
            );
        }

        if (spotType == null) {
            throw new IllegalArgumentException(
                "Spot type cannot be null"
            );
        }

        this.spotId = spotId;
        this.spotType = spotType;
        this.parkedVehicle = null;
    }

    public String getSpotId() {
        return spotId;
    }

    public SpotType getSpotType() {
        return spotType;
    }

    public boolean isAvailable() {
        return parkedVehicle == null;
    }
    // The synchronized keyword ensures that only one thread at a time can execute this method on the same ParkingSpot object.
    public synchronized void assignVehicle(Vehicle vehicle){
        if (vehicle == null) {
            throw new IllegalArgumentException(
                "Vehicle cannot be null"
            );
        }

        if (!isAvailable()) {
            throw new IllegalStateException(
                "Parking spot is already occupied"
            );
        }

        if (!ParkingRules.isCompatible(
                vehicle.getVehicleType(), spotType)) {

            throw new IllegalArgumentException(
                "Vehicle is not compatible with this spot"
            );
        }

        this.parkedVehicle = vehicle;
    }
    public synchronized Vehicle removeVehicle() {

        if (isAvailable()) {
            throw new IllegalStateException(
                "Parking spot is already empty"
            );
        }

        Vehicle vehicle = parkedVehicle;
        parkedVehicle = null;

        return vehicle;
    }
    public synchronized Vehicle getParkedVehicle() {
        return parkedVehicle;
    }
}