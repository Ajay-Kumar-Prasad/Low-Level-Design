import vehicle.*;
import parking.*;

import java.math.BigDecimal;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        // 1. Configure parking lot
        ParkingLot parkingLot = new ParkingLot(
            "P1",
            "City Parking"
        );

        ParkingFloor floor1 = new ParkingFloor(1);
        ParkingFloor floor2 = new ParkingFloor(2);

        floor1.addSpot(new ParkingSpot("A1", SpotType.COMPACT));
        floor1.addSpot(new ParkingSpot("A2", SpotType.LARGE));

        floor2.addSpot(new ParkingSpot("B1", SpotType.BIKE));
        floor2.addSpot(new ParkingSpot("B2", SpotType.LARGE));

        parkingLot.addFloor(floor1);
        parkingLot.addFloor(floor2);

        // 2. Configure pricing
        Map<VehicleType, BigDecimal> rates = Map.of(
            VehicleType.BIKE, new BigDecimal("20.00"),
            VehicleType.CAR, new BigDecimal("40.00"),
            VehicleType.TRUCK, new BigDecimal("80.00")
        );

        FeeCalculator feeCalculator = new FeeCalculator(rates);

        // 3. Initialize payment service
        PaymentService paymentService = new PaymentService();

        // 4. Initialize parking manager
        ParkingManager manager = new ParkingManager(
            parkingLot,
            new LowestFloorFirstStrategy(),
            feeCalculator,
            paymentService
        );

        // 5. Change parking strategy at runtime
        manager.setParkingStrategy(
            new NearestSpotStrategy()
        );

        // 6. Vehicle arrives
        Vehicle car = new Car("SK01A1000");

        System.out.println("===== VEHICLE ENTRY =====");

        ParkingTicket ticket = manager.parkVehicle(car);

        System.out.println("Ticket ID: " + ticket.getTicketId());
        System.out.println("Vehicle: " +
            ticket.getVehicle().getLicensePlate());
        System.out.println("Assigned Spot: " +
            ticket.getParkingSpot().getSpotId());
        System.out.println("Entry Time: " + ticket.getEntryTime());
        System.out.println("Ticket Status: " + ticket.getStatus());

        System.out.println("Available Spots: " +
            parkingLot.getAvailableSpotCount());

        // Simulate parking duration
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }

        // 7. Vehicle exits and pays using UPI
        System.out.println("\n===== VEHICLE EXIT =====");

        Payment payment = manager.processExit(
            ticket.getTicketId(),
            new UPIPaymentStrategy()
        );

        System.out.println("Payment ID: " + payment.getPaymentId());
        System.out.println("Payment Method: " +
            payment.getPaymentMethod());
        System.out.println("Payment Amount: ₹" + payment.getAmount());
        System.out.println("Payment Status: " + payment.getStatus());

        // 8. Display final ticket state
        System.out.println("\n===== FINAL STATUS =====");

        System.out.println("Exit Time: " + ticket.getExitTime());
        System.out.println("Ticket Status: " + ticket.getStatus());

        System.out.println("Available Spots: " +
            parkingLot.getAvailableSpotCount());

        // 9. Display payment history
        System.out.println("\n===== PAYMENT HISTORY =====");

        Map<String, Payment> payments =
            paymentService.getAllPayments();

        for (Payment p : payments.values()) {
            System.out.println(
                "Payment ID: " + p.getPaymentId()
                + " | Amount: ₹" + p.getAmount()
                + " | Method: " + p.getPaymentMethod()
                + " | Status: " + p.getStatus()
            );
        }
    }
}
