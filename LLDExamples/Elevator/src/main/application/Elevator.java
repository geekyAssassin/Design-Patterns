package Elevator.src.main.application;

import Elevator.src.main.application.observer.ElevatorObserver;
import Elevator.src.main.application.state.ElevatorState;
import Elevator.src.main.application.state.IdleState;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;

public class Elevator implements Runnable {

    public Elevator(int id) {
        this.id = id;
        this.currentFloor = new AtomicInteger(1);
        this.upRequests = new TreeSet<>();
        this.downRequests = new TreeSet<>((a, b) -> b - a);
        this.state = new IdleState();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    int id;
    AtomicInteger currentFloor = new AtomicInteger(0);
    private final List<ElevatorObserver> observers = new ArrayList<>();

    ElevatorState state;

    boolean isRunning;
    TreeSet<Integer> upRequests;

    public TreeSet<Integer> getUpRequests() {
        return upRequests;
    }

    public void setUpRequests(TreeSet<Integer> upRequests) {
        this.upRequests = upRequests;
    }

    public TreeSet<Integer> getDownRequests() {
        return downRequests;
    }

    public void setDownRequests(TreeSet<Integer> downRequests) {
        this.downRequests = downRequests;
    }

    TreeSet<Integer> downRequests;

    public void addObserver(ElevatorObserver observer) {
        observers.add(observer);
    }

    public void stopElevation() {

    }

    public Direction getDirection() {
        return state.getDirection();
    }

    public boolean isRunning() {
        return isRunning;
    }

    public void setCurrentFloor(int currentFloor) {
        this.currentFloor.set(currentFloor);
    }

    public int getCurrentFloor() {
        return currentFloor.get();
    }

    public void setState(ElevatorState state) {
        this.state = state;
    }

    public void notifyObservers() {

    }

    public void move() {}

    public void run() {}


    public void addRequest(Request request) {
    }

    public void stopElevator() {
    }
}
