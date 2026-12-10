package parking;

import vehicle.Vehicle;
import java.time.LocalDateTime;
import java.time.Duration;

public class ParkingTicket {

    private final String ticketId;
    private final Vehicle vehicle;
    private final ParkingSpot parkingSpot;
    private final LocalDateTime entryTime;

    private LocalDateTime exitTime;
    private TicketStatus status;

    public ParkingTicket(
            String ticketId,
            Vehicle vehicle,
            ParkingSpot parkingSpot) {

        if (ticketId == null || ticketId.isBlank()) {
            throw new IllegalArgumentException(
                "Ticket ID cannot be empty"
            );
        }

        if (vehicle == null || parkingSpot == null) {
            throw new IllegalArgumentException(
                "Vehicle and parking spot cannot be null"
            );
        }

        this.ticketId = ticketId;
        this.vehicle = vehicle;
        this.parkingSpot = parkingSpot;
        this.entryTime = LocalDateTime.now();

        this.exitTime = null;
        this.status = TicketStatus.ACTIVE;
    }

    public String getTicketId() {
        return ticketId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public TicketStatus getStatus() {
        return status;
    }

    public synchronized void closeTicket() {

        if (status != TicketStatus.ACTIVE) {
            throw new IllegalStateException(
                "Ticket is not active"
            );
        }

        this.exitTime = LocalDateTime.now();
        this.status = TicketStatus.COMPLETED;
    }

    public synchronized long getParkingDurationInMinutes() {

        LocalDateTime endTime =
            (exitTime != null) ? exitTime : LocalDateTime.now();

        return Duration.between(entryTime, endTime).toMinutes();
    }
}
