package com.example.LLDProjects.ParkingLotSystem.V1;

import java.math.BigDecimal;

public interface PaymentService {
    PaymentResult payment(String ticketId, BigDecimal amount);
}
