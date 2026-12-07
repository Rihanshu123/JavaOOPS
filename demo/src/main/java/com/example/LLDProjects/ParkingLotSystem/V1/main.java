package com.example.LLDProjects.ParkingLotSystem.V1;

import java.math.BigDecimal;
import java.time.Clock;
import java.util.Map;

public class main {
    public static void main(String[] args) {

        Clock clock = Clock.systemUTC();
        // Create parking floors
        ParkingFloor floor1 = new ParkingFloor("F1");

        floor1.addSpot(
            new ParkingSpot("F1-M1", SpotType.MOTORCYCLE)
        );

        floor1.addSpot(
            new ParkingSpot("F1-C1", SpotType.COMPACT)
        );

        floor1.addSpot(
            new ParkingSpot("F1-C2", SpotType.COMPACT)
        );

        floor1.addSpot(
            new ParkingSpot("F1-L1", SpotType.LARGE)
        );

        ParkingFloor floor2 = new ParkingFloor("F2");

        floor2.addSpot(
            new ParkingSpot("F2-L1", SpotType.LARGE)
        );

        // Create allocation strategy
        SpotAllocationStrategy strategy =
            new BestFitSpotAllocationStrategy();

        //Create pricing strategy
        PricingStrategy pricingStrategy = new HourlyPricingStrategy(Map.of(VehicleType.MOTORCYCLE, new BigDecimal("20"),
                    VehicleType.CAR, new BigDecimal("40"),
                    VehicleType.TRUCK, new BigDecimal("80")));
        
        //Create payment service
        PaymentService paymentService = new InMemoryPaymentService(clock);
        // Create parking lot
        ParkingLot parkingLot =
            new ParkingLot("PARKING-1", strategy, pricingStrategy, paymentService);

        parkingLot.addFloor(floor1);
        parkingLot.addFloor(floor2);

        // Create vehicle
        Vehicle car = new Vehicle(
            VehicleType.CAR,
            "HR26AB1234"
        );

        // Park vehicle
        ParkingTicket ticket =
            parkingLot.parkVehicle(car);

        System.out.println("Vehicle parked successfully!");

        System.out.println(
            "Ticket ID: " + ticket.getTicketId()
        );

        PaymentReceipt receipt = parkingLot.exitVehicle(ticket.getTicketId());
        System.out.println("\nVehicle exited!");

        System.out.println(
            "Transaction ID: " + receipt.getTransactionId()
        );

        System.out.println(
            "Amount Paid: ₹" + receipt.getAmountPaid()
        );

        System.out.println(
            "Duration: " + receipt.getParkingDuration()
        );

        System.out.println(
            "Available Spots: " + floor1.getAvailableCapacity()
        );
    }
}
