# Facade Pattern - Home Theater System

## Introduction

We will look into a pattern that **alters the interface to simplify an interface**. Instead of interacting with multiple complex subsystems individually, the Facade Pattern provides a single unified interface.

## Problem: Without Facade

When using multiple subsystems without a facade, the client code becomes complex and tightly coupled:

```java
// Complex client code interacting with multiple components directly
popper.on();
popper.off();

lights.dim(10);

screen.up();
screen.down();

projector.on();
projector.setInput(player);
projector.wideScreenMode();

amp.on();
amp.setStreamingPlayer(player);
amp.setStereoSound();
amp.setVolume(20);

player.on();
player.play(movie);
```

## Solution: The Subsystem Architecture

![Home Theater System Diagram](Home_Theater.png)

The home theater system consists of several components:

- **Tuner**: Manages radio frequency tuning
- **Amplifier**: Controls audio output and volume
- **StreamingPlayer**: Plays movies/content
- **Projector**: Displays video on screen
- **Screen**: Controls screen position
- **PopcornPopper**: Controls popcorn popping
- **TheaterLights**: Controls lighting

## Home Theater Facade

![Home Theater Facade Pattern](Home_Theater_Facade.png)

The **Facade Pattern** provides a unified interface that simplifies the interaction with the complex subsystem:

```java
public class HomeTheaterFacade {
    private Amplifier amp;
    private Tuner tuner;
    private StreamingPlayer player;
    private Projector projector;
    private TheaterLights lights;
    private Screen screen;
    private PopcornPopper popper;

    /**
     * Constructor initializes all subsystem components
     */
    public HomeTheaterFacade(
            Amplifier amp,
            Tuner tuner,
            StreamingPlayer player,
            Projector projector,
            TheaterLights lights,
            Screen screen,
            PopcornPopper popper) {
        this.amp = amp;
        this.tuner = tuner;
        this.player = player;
        this.projector = projector;
        this.lights = lights;
        this.screen = screen;
        this.popper = popper;
    }

    /**
     * Simplifies complex setup: turns on all devices and prepares for movie
     */
    public void watchMovie(String movie) {
        // Start popcorn
        popper.on();
        popper.pop();

        // Dim lights for better viewing experience
        lights.on();
        lights.dim(10);

        // Prepare screen
        screen.down();

        // Configure projector
        projector.on();
        projector.setInput(player);
        projector.wideScreenMode();

        // Setup audio system
        amp.on();
        amp.setStreamingPlayer(player);
        amp.setStereoSound();
        amp.setVolume(20);

        // Start playback
        player.on();
        player.play(movie);
    }

    /**
     * Simplifies shutdown: turns off all devices
     */
    public void endMovie() {
        // Stop playback
        player.stop();
        player.off();

        // Turn off amplifier
        amp.off();

        // Raise screen
        screen.up();

        // Turn off projector
        projector.off();

        // Turn on lights to normal
        lights.on();
        lights.dim(100);

        // Stop popcorn popper
        popper.off();
    }

    /**
     * Additional convenience method for listening to radio
     */
    public void listenToRadio(String frequency) {
        tuner.on();
        tuner.setFm();
        tuner.setFrequency(frequency);
        amp.on();
        amp.setTuner(tuner);
        amp.setVolume(15);
    }

    /**
     * Stop radio listening
     */
    public void endRadio() {
        tuner.off();
        amp.off();
    }
}
```

## Client Usage

With the Facade pattern, client code becomes much simpler:

```java
public class HomeTheaterExample {
    public static void main(String[] args) {
        // Initialize components
        Amplifier amp = new Amplifier();
        Tuner tuner = new Tuner();
        StreamingPlayer player = new StreamingPlayer();
        Projector projector = new Projector();
        TheaterLights lights = new TheaterLights();
        Screen screen = new Screen();
        PopcornPopper popper = new PopcornPopper();

        // Create facade
        HomeTheaterFacade homeTheater = new HomeTheaterFacade(
            amp, tuner, player, projector, lights, screen, popper
        );

        // Simple one-line calls instead of complex setup
        homeTheater.watchMovie("Inception");
        // ... watch movie ...
        homeTheater.endMovie();
    }
}
```

## Pattern Definition

**The Facade Pattern** provides a **unified interface to a set of interfaces in a subsystem**.

### Key Characteristics:

- **Defines a higher-level interface** that makes the subsystem easier to use
- **Decouples client code** from complex subsystem components
- **Simplifies the interaction** by providing a single entry point
- **Reduces dependencies** between client and subsystem classes
- **Provides a convenience layer** for common use cases
