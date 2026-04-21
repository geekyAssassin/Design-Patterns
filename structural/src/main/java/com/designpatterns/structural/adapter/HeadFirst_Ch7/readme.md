# Adapter Pattern

## Introduction

**Adapt a design expecting one interface to a class that implements a different interface.**

**The adapter acts as the middleman** by receiving requests from the client and converting them into requests that make sense for the vendor classes.

---

## Example Use Case: Duck and Turkey Adaptation

### Step 1: Define Target Interface (Duck)

```java
public interface Duck {
    public void quack();
    public void fly();
}
```

### Step 2: Implement Target Interface (MallardDuck)

```java
public class MallardDuck implements Duck {
    public void quack() {
        System.out.println("Quack");
    }

    public void fly() {
        System.out.println("I am Flying");
    }
}
```

### Step 3: Define Adaptee Interface (Turkey)

```java
public interface Turkey {
    public void gobble();
    public void fly();
}
```

### Step 4: Implement Adaptee Class (WildTurkey)

```java
public class WildTurkey implements Turkey {
    public void gobble() {
        System.out.println("gobble gobble");
    }

    public void fly() {
        System.out.println("I am Flying a short distance");
    }
}
```

### Step 5: Create the Adapter Class

**Problem:** You are short on duck objects and want to use Turkey objects instead.

**Solution:** Create an adapter that implements the Duck interface and adapts calls to the Turkey interface.

```java
public class TurkeyAdapter implements Duck {
    private Turkey turkey;

    public TurkeyAdapter(Turkey turkey) {
        this.turkey = turkey;
    }

    @Override
    public void quack() {
        // Adapt quack() call to gobble()
        turkey.gobble();
    }

    @Override
    public void fly() {
        // Adapt fly() call from Turkey
        turkey.fly();
    }
}
```

---

## Adapter Pattern Definition

**The Adapter Pattern** — Converts the interface of a class into another interface that the client expects. This pattern allows classes with incompatible interfaces to work together.

### Pattern Structure

![Adapter Pattern Diagram](Adapter.png)

The diagram above shows:

- **Client:** Expects the Target interface
- **Target:** The expected interface that the client uses
- **Adapter:** Implements the Target interface and translates calls to the Adaptee
- **Adaptee:** The existing class with a different interface

---

## Key Benefits

- **Enables integration** of incompatible interfaces
- **Promotes code reuse** by adapting existing classes
- **Maintains Single Responsibility Principle** by separating adaptation logic
- **Flexible and extensible** design approach
