package com.example.LLDProjects.ElevatorSystem.V1;

import java.util.List;

public interface DispatchStrategy {
    ElevatorCar selectElevator(List<ElevatorCar> elevators, HallRequest request);
}
