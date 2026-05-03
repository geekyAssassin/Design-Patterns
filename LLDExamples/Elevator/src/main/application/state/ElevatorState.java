package Elevator.src.main.application.state;

import Elevator.src.main.application.Direction;
import Elevator.src.main.application.Elevator;
import Elevator.src.main.application.Request;

public interface ElevatorState {
    void addRequest(Elevator elevator, Request request);
    Direction getDirection();
    void move(Elevator elevator);
}
