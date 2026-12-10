package vehicle;
public abstract class Vehicle {
    // It means the internal state of a class cannot be directly modified by other classes.
    // Once a vehicle is created, its registration number and type should not change.
    private final String licensePlate;
    private final VehicleType vehicleType;

    protected Vehicle(String licensePlate, VehicleType vehicleType){
        if (licensePlate == null || licensePlate.isBlank()){
            throw new IllegalArgumentException("License plate cannot be empty");
        }
        this.licensePlate = licensePlate;
        this.vehicleType = vehicleType;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }
}