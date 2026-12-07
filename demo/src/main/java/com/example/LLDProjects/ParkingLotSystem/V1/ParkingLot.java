package com.example.LLDProjects.ParkingLotSystem.V1;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class ParkingLot {
    private final String parkingLotId;
    private final Map<String, ParkingFloor> floors;
    private final Map<String, ParkingTicket> activeTicketsById;
    private final Map<String, ParkingTicket> activeTicketsByVehicle;
    private final SpotAllocationStrategy strategy;
    private final Clock clock;
    private final PricingStrategy pricingStrategy;
    private final PaymentService service;
    public ParkingLot(String parkingLotId,SpotAllocationStrategy allocationStrategy,  PricingStrategy pricingStrategy, PaymentService paymentService)
    {
        this(parkingLotId, allocationStrategy, Clock.systemUTC(), pricingStrategy, paymentService);
    }

    public ParkingLot(String parkingLotId, SpotAllocationStrategy allocationStrategy, Clock clock, PricingStrategy pricingStrategy, PaymentService paymentService) 
    {

        this.parkingLotId = parkingLotId;
        this.strategy = allocationStrategy;
        this.clock = clock;
        this.pricingStrategy =pricingStrategy;
        this.service = paymentService;

        this.floors = new LinkedHashMap<>();

        this.activeTicketsById = new HashMap<>();
        this.activeTicketsByVehicle = new HashMap<>();
    }

    public void addFloor(ParkingFloor floor){
        if (floors.putIfAbsent(floor.getFloor(), floor) != null) {
            throw new IllegalArgumentException(
                "Floor already exists"
            );
        }
    }

    public ParkingTicket parkVehicle(Vehicle vehicle){
        if(vehicle == null) throw new IllegalArgumentException("Invalid vehicle");
        String regNumber =vehicle.getRegistrationNumber();
        //if vehicle is already parked
        if(activeTicketsByVehicle.containsKey(regNumber)){
            throw new IllegalArgumentException("Vehicle is already parked.");
        }
        //get suitable spot across all floors
        for(ParkingFloor floor : floors.values()){
            ParkingSpot spot = strategy.findSpot(floor, vehicle);
            if(spot == null){
                continue;
            }
            floor.occupySpot(spot, vehicle);
            // Generate ticket.
            ParkingTicket ticket = new ParkingTicket(
                parkingLotId,
                vehicle,
                floor.getFloor(),
                spot.getParkingSpotId(),
                clock.instant()
            );
            // Maintain active ticket records.
            activeTicketsById.put(
                ticket.getTicketId(),
                ticket
            );

            activeTicketsByVehicle.put(
                regNumber,
                ticket
            );
            return ticket;
        }
        throw new IllegalStateException(
            "No suitable parking spot available"
        );
    }

    public ParkingTicket getTicket(String ticketId) {
        return activeTicketsById.get(ticketId);
    }

    public ParkingTicket getTicketByVehicle(String registrationNumber) {
        return activeTicketsByVehicle.get(registrationNumber);
    }

    public String getParkingLotId() {
        return parkingLotId;
    }

    public PaymentReceipt exitVehicle(String ticketId){
        ParkingTicket ticket = activeTicketsById.get(ticketId);
        if(ticketId ==  null){
            throw new IllegalArgumentException("\"Invalid or already closed parking ticket\"");
        }
        //get exit time
        Instant exitTime = clock.instant();
        BigDecimal amount = pricingStrategy.CalculateFees(ticket, exitTime);
        //Process payment
        PaymentResult paymentResult = service.payment(ticketId, amount);
        if (paymentResult == null || !paymentResult.isSuccessful()) {
        throw new IllegalStateException(
            "Payment failed. Vehicle remains parked."
        );
    }

    // 5. Find the corresponding floor
    ParkingFloor floor = floors.get(ticket.getFloorId());

    if (floor == null) {
        throw new IllegalStateException(
            "Parking floor not found"
        );
    }

    // 6. Release parking spot
    floor.releaseSpot(ticket.getSpotId());

    // 7. Remove active ticket records
    activeTicketsById.remove(ticketId);

    activeTicketsByVehicle.remove(
        ticket.getVehicle().getRegistrationNumber()
    );
    return new PaymentReceipt(
        ticket.getTicketId(),
        paymentResult.getTransactionId(),
        ticket.getVehicle().getRegistrationNumber(),
        ticket.getFloorId(),
        ticket.getSpotId(),
        ticket.getEntryTime(),
        exitTime,
        amount
    );

    }
}
