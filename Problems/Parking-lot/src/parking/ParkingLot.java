package parking;

import java.util.Map;
import java.util.HashMap;
import java.util.Collections;

public class ParkingLot{
    private final String lotId;
    private final String name;
    private final Map<Integer, ParkingFloor> floors;

    public ParkingLot(String lotId, String name){
        if (lotId == null || lotId.isBlank()) {
            throw new IllegalArgumentException(
                "Parking lot ID cannot be empty"
            );
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                "Parking lot name cannot be empty"
            );
        }
        this.lotId = lotId;
        this.name = name;
        this.floors = new HashMap<>();
    }

    public String getLotId() {
        return lotId;
    }

    public String getName() {
        return name;
    }
    public synchronized void addFloor(ParkingFloor floor){
        if (floor == null) {
            throw new IllegalArgumentException(
                "Parking floor cannot be null"
            );
        }
        int floorNumber = floor.getFloorNumber();
        if (floors.containsKey(floorNumber)) {
            throw new IllegalStateException(
                "Floor already exists: " + floorNumber
            );
        }
        floors.put(floorNumber, floor);
    }
    public synchronized ParkingFloor getFloor(int floorNumber) {
        return floors.get(floorNumber);
    }
    public synchronized Map<Integer, ParkingFloor> getFloors() {
        return Collections.unmodifiableMap(
            new HashMap<>(floors)
        );
    }
    public synchronized int getTotalSpotCount() {

        int count = 0;
        for (ParkingFloor floor : floors.values()) {
            count += floor.getSpots().size();
        }
        return count;
    }
    public synchronized int getAvailableSpotCount() {
        int count = 0;
        for (ParkingFloor floor : floors.values()) {
            count += floor.getAvailableSpotCount();
        }
        return count;
    }
}