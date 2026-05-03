package Elevator.src.main.application.state;

import Elevator.src.main.application.Direction;
import Elevator.src.main.application.Elevator;
import Elevator.src.main.application.Request;
import Elevator.src.main.application.RequestSource;

public class MovingDownState implements ElevatorState{
    @Override
    public void addRequest(Elevator elevator, Request request) {
        if(request.getSource() == RequestSource.INTERNAL) {
            if(request.getTargetFloor() > elevator.getCurrentFloor()) {
                elevator.getUpRequests().add(request.getTargetFloor());
            } else {
                elevator.getDownRequests().add(request.getTargetFloor());
            }
            return;
        }

        if(request.getDirection() == Direction.DOWN && request.getTargetFloor() <=elevator.getCurrentFloor()) {
            elevator.getDownRequests().add(request.getTargetFloor());
        } else if (request.getDirection() == Direction.UP) {
            elevator.getUpRequests().add(request.getTargetFloor());
        }
    }

    @Override
    public Direction getDirection() {
        return Direction.DOWN;
    }

    @Override
    public void move(Elevator elevator) {
        if(elevator.getDownRequests().isEmpty()) {
            elevator.setState(new IdleState());
            return;
        }

        Integer nextFloor = elevator.getDownRequests().getFirst();
        elevator.setCurrentFloor((elevator.getCurrentFloor() -1));

        if(elevator.getCurrentFloor() == nextFloor) {
            System.out.println("Elevator " + elevator.getId() + " stopped at floor " + nextFloor);
            elevator.getDownRequests().pollFirst();
        }

        if(elevator.getDownRequests().isEmpty()) {
            elevator.setState(new IdleState());
        }
    }
}