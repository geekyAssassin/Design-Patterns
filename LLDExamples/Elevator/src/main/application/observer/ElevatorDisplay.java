package Elevator.src.main.application.observer;

import Elevator.src.main.application.Elevator;

public class ElevatorDisplay implements ElevatorObserver{
    @Override
    public void update(Elevator elevator) {
        System.out.println("[DISPLAY] Elevator " + elevator.getId()  + " | current floor" +
                ": " + elevator.getCurrentFloor() +
                "| Direction: " + elevator.getDirection());
    }
}
