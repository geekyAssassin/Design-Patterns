package Elevator.src.main.application;

public class ElevatorApplication {
    public static void main() throws InterruptedException {
        int numElevators = 2;
        ElevatorService service = ElevatorService.getInstance(numElevators);
        service.start();

        System.out.println("Elevator system started. ConsoleDisplay is observing.\n");

        service.requestElevator(5, Direction.UP);
        Thread.sleep(100);

        service.selectFloor(0, 10);
        Thread.sleep(100);

        service.selectFloor(1,1);

        System.out.println("\n--- Letting simulation run for 1 second ---");
        Thread.sleep(1000);

        // Shutdown the system
        service.shutDown();
        System.out.println("\n--- SIMULATION END ---");

    }
}
