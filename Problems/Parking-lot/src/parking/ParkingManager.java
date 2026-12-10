
package parking;

import vehicle.Vehicle;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class ParkingManager {

    private final ParkingLot parkingLot;
    private volatile ParkingStrategy parkingStrategy;

    private final FeeCalculator feeCalculator;
    private final PaymentService paymentService;

    private final Map<String, ParkingTicket> activeTickets;
    private final java.util.Set<String> activeVehiclePlates;

    public ParkingManager(
            ParkingLot parkingLot,
            ParkingStrategy parkingStrategy,
            FeeCalculator feeCalculator,
            PaymentService paymentService) {

        if (parkingLot == null ||
            parkingStrategy == null ||
            feeCalculator == null ||
            paymentService == null) {

            throw new IllegalArgumentException(
                "Dependencies cannot be null"
            );
        }

        this.parkingLot = parkingLot;
        this.parkingStrategy = parkingStrategy;
        this.feeCalculator = feeCalculator;
        this.paymentService = paymentService;

        this.activeTickets = new ConcurrentHashMap<>();
        this.activeVehiclePlates = ConcurrentHashMap.newKeySet();
    }

    public void setParkingStrategy(ParkingStrategy strategy) {

        if (strategy == null) {
            throw new IllegalArgumentException(
                "Strategy cannot be null"
            );
        }

        this.parkingStrategy = strategy;
    }

    // ---------------- PARK VEHICLE ----------------

    public ParkingTicket parkVehicle(Vehicle vehicle) {

        if (vehicle == null) {
            throw new IllegalArgumentException(
                "Vehicle cannot be null"
            );
        }

        String plate = vehicle.getLicensePlate();

        if (!activeVehiclePlates.add(plate)) {
            throw new IllegalStateException(
                "Vehicle is already parked"
            );
        }

        ParkingSpot assignedSpot = null;
        boolean success = false;

        try {

            int maxAttempts = parkingLot.getTotalSpotCount();

            for (int i = 0; i < maxAttempts; i++) {

                ParkingSpot candidate =
                    parkingStrategy.findSpot(parkingLot, vehicle);

                if (candidate == null) {
                    break;
                }

                try {
                    candidate.assignVehicle(vehicle);
                    assignedSpot = candidate;
                    break;

                } catch (IllegalStateException exception) {
                    // Candidate was occupied by another thread.
                    // Retry allocation.
                }
            }

            if (assignedSpot == null) {
                throw new IllegalStateException(
                    "No parking spot available"
                );
            }

            String ticketId = UUID.randomUUID().toString();

            ParkingTicket ticket = new ParkingTicket(
                ticketId,
                vehicle,
                assignedSpot
            );

            activeTickets.put(ticketId, ticket);

            success = true;

            return ticket;

        } finally {

            if (!success) {

                if (assignedSpot != null) {
                    assignedSpot.removeVehicle();
                }

                activeVehiclePlates.remove(plate);
            }
        }
    }

    // ---------------- EXIT VEHICLE ----------------

    public Payment processExit(
            String ticketId,
            PaymentStrategy paymentStrategy) {

        if (ticketId == null || ticketId.isBlank()) {
            throw new IllegalArgumentException(
                "Invalid ticket ID"
            );
        }

        if (paymentStrategy == null) {
            throw new IllegalArgumentException(
                "Payment strategy cannot be null"
            );
        }

        ParkingTicket ticket = activeTickets.get(ticketId);

        if (ticket == null) {
            throw new IllegalStateException(
                "Active ticket not found"
            );
        }

        synchronized (ticket) {

            if (ticket.getStatus() != TicketStatus.ACTIVE) {
                throw new IllegalStateException(
                    "Ticket is not active"
                );
            }

            // STEP 1: Calculate parking fee

            BigDecimal fee = feeCalculator.calculateFee(ticket);

            System.out.println("Parking fee: ₹" + fee);

            // STEP 2: Process payment

            Payment payment = paymentService.processPayment(
                ticketId,
                fee,
                paymentStrategy
            );

            // STEP 3: Check payment result

            if (payment.getStatus() != PaymentStatus.SUCCESS) {

                System.out.println(
                    "Payment failed. Vehicle remains parked."
                );

                return payment;
            }

            // STEP 4: Close ticket

            ticket.closeTicket();

            // STEP 5: Release parking spot

            ticket.getParkingSpot().removeVehicle();

            // STEP 6: Remove active ticket

            activeTickets.remove(ticketId, ticket);

            // STEP 7: Allow vehicle to park again

            activeVehiclePlates.remove(
                ticket.getVehicle().getLicensePlate()
            );

            System.out.println("Vehicle exited successfully.");

            return payment;
        }
    }

    public ParkingTicket getActiveTicket(String ticketId) {
        return activeTickets.get(ticketId);
    }

    public Map<String, ParkingTicket> getActiveTickets() {
        return Map.copyOf(activeTickets);
    }

    public ParkingLot getParkingLot() {
        return parkingLot;
    }

    public ParkingStrategy getParkingStrategy() {
        return parkingStrategy;
    }
}
