package com.example.LLDProjects.ParkingLotSystem.V1;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;
import java.util.EnumMap;
import java.util.Map;

public class HourlyPricingStrategy implements PricingStrategy{
    private final Map<VehicleType, BigDecimal> hourlyRates;
    public HourlyPricingStrategy(Map<VehicleType, BigDecimal> hourlyRates) {
        this.hourlyRates = new EnumMap<>(VehicleType.class);
        for(VehicleType type : VehicleType.values()){
            BigDecimal rate = hourlyRates.get(type);

            if (rate == null || rate.signum() < 0) {
                throw new IllegalArgumentException(
                    "Invalid hourly rate for " + type
                );
            }

            this.hourlyRates.put(type, rate);
        }
    }
    @Override
    public BigDecimal CalculateFees(ParkingTicket ticket, Instant exitTime) {
        Duration duration = Duration.between(ticket.getEntryTime(), exitTime);
        if(duration.isNegative()){
            throw new IllegalArgumentException("Exit time cannot be before entry time.");
        }
        long hours = duration.toHours();

        // Round up to the next hour.
        if (!duration.minusHours(hours).isZero()) {
            hours++;
        }

        // Minimum one hour charge.
        hours = Math.max(1, hours);

        BigDecimal hourlyRate =
            hourlyRates.get(ticket.getVehicle().getType());

        return hourlyRate.multiply(
            BigDecimal.valueOf(hours)
        );
    }
    
}
