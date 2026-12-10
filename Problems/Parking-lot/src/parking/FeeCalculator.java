
package parking;

import vehicle.VehicleType;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;

public class FeeCalculator {

    private static final long MINUTES_PER_HOUR = 60;

    private final Map<VehicleType, BigDecimal> hourlyRates;

    public FeeCalculator(Map<VehicleType, BigDecimal> hourlyRates) {

        if (hourlyRates == null || hourlyRates.isEmpty()) {
            throw new IllegalArgumentException(
                "Pricing configuration cannot be empty"
            );
        }

        this.hourlyRates = Map.copyOf(hourlyRates);
    }

    public BigDecimal calculateFee(ParkingTicket ticket) {

        if (ticket == null) {
            throw new IllegalArgumentException(
                "Parking ticket cannot be null"
            );
        }

        VehicleType vehicleType =
            ticket.getVehicle().getVehicleType();

        BigDecimal hourlyRate = hourlyRates.get(vehicleType);

        if (hourlyRate == null) {
            throw new IllegalArgumentException(
                "No pricing configured for: " + vehicleType
            );
        }

        long durationMinutes =
            ticket.getParkingDurationInMinutes();

        long billableHours = Math.max(
            1,
            (durationMinutes + MINUTES_PER_HOUR - 1)
                / MINUTES_PER_HOUR
        );

        return hourlyRate.multiply(
            BigDecimal.valueOf(billableHours)
        ).setScale(2, RoundingMode.HALF_UP);
    }
}
