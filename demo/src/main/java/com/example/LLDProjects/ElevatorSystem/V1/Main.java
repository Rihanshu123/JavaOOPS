package com.example.LLDProjects.ElevatorSystem.V1;

public class Main {
    public static void main(String[] args) {
        ElevatorController controller = new ElevatorController(1, 10, new NearestElevatorStrategy());
        ElevatorCar e1 = new ElevatorCar("E1",1,10,3);
        ElevatorCar e2 = new ElevatorCar("E2",1,10,5);
        ElevatorCar e3 = new ElevatorCar("E3",1,10,8);
        controller.addElevator(e1);
        controller.addElevator(e2);
        controller.addElevator(e3);

        //Make e1 and e3 busy
        e1.requestFloor(9);
        e3.requestFloor(2);

        //Passanger now requests an elevator at floor 6
        HallRequest request = new HallRequest(6, Direction.DOWN);
        ElevatorCar selected =
            controller.dispatchElevatorForRequest(request);

        System.out.println(
            "Selected elevator: " +
            selected.getElevatorId()
        );
        //Simulate elevator movement.
        for (int i = 0; i < 10; i++) {

            controller.stepAllElevators();

            System.out.println("\nStep " + (i + 1));

            for (ElevatorCar elevator :
                    controller.getAllElevators()) {

                System.out.println(
                    elevator.getElevatorId()
                    + " | Floor: " + elevator.getCurrentFloor()
                    + " | Direction: " + elevator.getDirection()
                    + " | State: " + elevator.getState()
                );
            }
        }

    }

     public static void printState(ElevatorCar elevator) {

        System.out.println(
            "Floor: " + elevator.getCurrentFloor()
            + " | Direction: " + elevator.getDirection()
            + " | State: " + elevator.getState()
            + " | Up Stops: " + elevator.getUpStops()
            + " | Down Stops: " + elevator.getDownStops()
        );
    }
}
