package parking;

import vehicle.VehicleType;

public class ParkingRules {
    public static boolean isCompatible(VehicleType vehicleType, SpotType spotType){
        switch (vehicleType) {
            case BIKE:
                return true;
            case CAR:
                return spotType == SpotType.COMPACT || spotType == SpotType.LARGE;
            case TRUCK:
                return spotType == SpotType.LARGE;
            default:
                return false;
        }
    }
}