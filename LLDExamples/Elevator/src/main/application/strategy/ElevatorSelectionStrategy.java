package Elevator.src.main.application.strategy;

import Elevator.src.main.application.Elevator;
import Elevator.src.main.application.Request;

import java.util.List;
import java.util.Optional;

public interface ElevatorSelectionStrategy {
    Optional<Elevator> selectElevator(List<Elevator> elevators, Request request);
}
