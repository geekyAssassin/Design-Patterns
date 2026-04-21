# Command Pattern - Head First Design Patterns (Chapter 6)

## Introduction

**The Command Pattern** encapsulates a request as an object, thereby letting you parameterize other objects with different requests, queue or log requests, and support undoable operations.

### Real-World Scenario: Remote Control

You have a **Remote Control** with **7 programmable slots**. Each slot can be programmed with a different device or action. There are many vendor classes like:

- Outdoor Light
- Ceiling Light
- Ceiling Fan
- Stereo System
- Garage Door
- And many more...

### Example: Diner Ordering System

In a restaurant scenario:

- **Client** creates an order
- **Waitress** takes the order and passes it to the kitchen
- **Short Order Cook** has the knowledge required to prepare the meal

![Diner Command Pattern](Diner.png)

---

## Command Pattern Defined

**Definition:** _Encapsulates a request as an object thereby letting you parameterize other objects with different requests, queue or log requests, and support undoable operations._

### Key Components:

1. **Client** - Responsible for creating a `ConcreteCommand` and setting its receiver
2. **Invoker** - Holds a command and at some point asks the command to carry out the request
3. **Command Interface** - Declares an interface for all commands
4. **ConcreteCommand** - Defines a binding between an action and receiver. The Invoker makes a request by calling the `execute()` method
5. **Receiver** - Knows how to perform the work needed to carry out the request

![Command Pattern Diagram](Command_Pattern.png)

---

## Implementing Remote Control

### Step 1: Command Interface

Create a simple interface that all commands must implement:

```java
public interface Command {
    void execute();
    void undo();
}
```

### Step 2: Receiver Classes

These are the objects that perform the actual work:

```java
// Light Receiver
public class Light {
    private String location;

    public Light(String location) {
        this.location = location;
    }

    public void on() {
        System.out.println(location + " light is ON");
    }

    public void off() {
        System.out.println(location + " light is OFF");
    }
}

// Ceiling Fan Receiver
public class CeilingFan {
    public static final int OFF = 0;
    public static final int LOW = 1;
    public static final int MEDIUM = 2;
    public static final int HIGH = 3;

    private String location;
    private int speed;

    public CeilingFan(String location) {
        this.location = location;
        this.speed = OFF;
    }

    public void high() {
        speed = HIGH;
        System.out.println(location + " ceiling fan is on high");
    }

    public void medium() {
        speed = MEDIUM;
        System.out.println(location + " ceiling fan is on medium");
    }

    public void low() {
        speed = LOW;
        System.out.println(location + " ceiling fan is on low");
    }

    public void off() {
        speed = OFF;
        System.out.println(location + " ceiling fan is off");
    }

    public int getSpeed() {
        return speed;
    }
}
```

### Step 3: ConcreteCommand Classes

These implement the Command interface and bind an action to a receiver:

```java
// Light On Command
public class LightOnCommand implements Command {
    private Light light;

    public LightOnCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.on();
    }

    @Override
    public void undo() {
        light.off();
    }
}

// Light Off Command
public class LightOffCommand implements Command {
    private Light light;

    public LightOffCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.off();
    }

    @Override
    public void undo() {
        light.on();
    }
}

// Ceiling Fan High Command
public class CeilingFanHighCommand implements Command {
    private CeilingFan ceilingFan;
    private int previousSpeed;

    public CeilingFanHighCommand(CeilingFan ceilingFan) {
        this.ceilingFan = ceilingFan;
    }

    @Override
    public void execute() {
        previousSpeed = ceilingFan.getSpeed();
        ceilingFan.high();
    }

    @Override
    public void undo() {
        if (previousSpeed == CeilingFan.HIGH) {
            ceilingFan.high();
        } else if (previousSpeed == CeilingFan.MEDIUM) {
            ceilingFan.medium();
        } else if (previousSpeed == CeilingFan.LOW) {
            ceilingFan.low();
        } else if (previousSpeed == CeilingFan.OFF) {
            ceilingFan.off();
        }
    }
}

// No Command Implementation (for empty slots)
public class NoCommand implements Command {
    @Override
    public void execute() {
    }

    @Override
    public void undo() {
    }
}
```

### Step 4: Invoker Class

The Remote Control acts as the Invoker:

```java
public class RemoteControl {
    private static final int SLOT_COUNT = 7;
    private Command[] onCommands;
    private Command[] offCommands;
    private Command lastCommand;

    public RemoteControl() {
        onCommands = new Command[SLOT_COUNT];
        offCommands = new Command[SLOT_COUNT];

        // Initialize all slots with NoCommand
        Command noCommand = new NoCommand();
        for (int i = 0; i < SLOT_COUNT; i++) {
            onCommands[i] = noCommand;
            offCommands[i] = noCommand;
        }
        lastCommand = noCommand;
    }

    public void setCommand(int slot, Command onCommand, Command offCommand) {
        if (slot >= 0 && slot < SLOT_COUNT) {
            onCommands[slot] = onCommand;
            offCommands[slot] = offCommand;
        }
    }

    public void onButtonWasPressed(int slot) {
        if (slot >= 0 && slot < SLOT_COUNT) {
            onCommands[slot].execute();
            lastCommand = onCommands[slot];
        }
    }

    public void offButtonWasPressed(int slot) {
        if (slot >= 0 && slot < SLOT_COUNT) {
            offCommands[slot].execute();
            lastCommand = offCommands[slot];
        }
    }

    public void undoButtonWasPressed() {
        lastCommand.undo();
    }

    @Override
    public String toString() {
        StringBuilder stringBuff = new StringBuilder();
        stringBuff.append("\n------ Remote Control ------\n");
        for (int i = 0; i < onCommands.length; i++) {
            stringBuff.append("[slot ").append(i).append("] ")
                    .append(onCommands[i].getClass().getName())
                    .append("    ")
                    .append(offCommands[i].getClass().getName())
                    .append("\n");
        }
        return stringBuff.toString();
    }
}
```

### Step 5: Client Code

Using the Remote Control:

```java
public class RemoteControlTest {
    public static void main(String[] args) {
        // Create the invoker
        RemoteControl remoteControl = new RemoteControl();

        // Create receivers
        Light livingRoomLight = new Light("Living Room");
        Light kitchenLight = new Light("Kitchen");
        CeilingFan ceilingFan = new CeilingFan("Living Room");

        // Create commands
        LightOnCommand livingRoomLightOn = new LightOnCommand(livingRoomLight);
        LightOffCommand livingRoomLightOff = new LightOffCommand(livingRoomLight);
        LightOnCommand kitchenLightOn = new LightOnCommand(kitchenLight);
        LightOffCommand kitchenLightOff = new LightOffCommand(kitchenLight);
        CeilingFanHighCommand ceilingFanHigh = new CeilingFanHighCommand(ceilingFan);

        // Program the remote
        remoteControl.setCommand(0, livingRoomLightOn, livingRoomLightOff);
        remoteControl.setCommand(1, kitchenLightOn, kitchenLightOff);
        remoteControl.setCommand(2, ceilingFanHigh, new CeilingFanOffCommand(ceilingFan));

        System.out.println(remoteControl);

        // Press buttons
        remoteControl.onButtonWasPressed(0);
        remoteControl.offButtonWasPressed(0);
        remoteControl.onButtonWasPressed(1);
        remoteControl.offButtonWasPressed(1);
        remoteControl.onButtonWasPressed(2);

        // Undo functionality
        remoteControl.undoButtonWasPressed();
    }
}
```

---

## Key Benefits

- **Decoupling** - Decouples the object that invokes an operation from the one that knows how to perform it
- **Queuing and Logging** - Commands can be queued, logged, and executed asynchronously
- **Undo/Redo** - Easy to implement undo and redo functionality
- **Macro Commands** - Can combine multiple commands
- **Extensibility** - Easy to add new commands without modifying existing code
