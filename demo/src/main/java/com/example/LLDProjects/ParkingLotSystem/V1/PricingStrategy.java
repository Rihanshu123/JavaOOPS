package com.example.LLDProjects.ParkingLotSystem.V1;

import java.math.BigDecimal;
import java.time.Instant;

public interface PricingStrategy {
    BigDecimal CalculateFees(ParkingTicket ticket, Instant exitTime);
}
