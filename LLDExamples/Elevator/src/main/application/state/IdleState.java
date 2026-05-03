package Elevator.src.main.application.state;

import Elevator.src.main.application.Direction;
import Elevator.src.main.application.Elevator;
import Elevator.src.main.application.Request;

public class IdleState implements ElevatorState{
    @Override
    public void addRequest(Elevator elevator, Request request) {
        if(request.getTargetFloor() > elevator.getCurrentFloor()) {
            elevator.getUpRequests().add(request.getTargetFloor());
        } else if(request.getTargetFloor() < elevator.getCurrentFloor()) {
            elevator.getDownRequests().add(request.getTargetFloor());
        }
    }

    @Override
    public Direction getDirection() {
        return Direction.IDLE;
    }

    @Override
    public void move(Elevator elevator) {
        if(!elevator.getUpRequests().isEmpty()) {
            elevator.setState(new MovingUpState());
        } else if(!elevator.getDownRequests().isEmpty()) {
            elevator.setState(new MovingDownState());
        }
    }
}
