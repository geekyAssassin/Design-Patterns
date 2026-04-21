# Template Method Pattern

## Introduction

**The Template Method Pattern is a behavioral design pattern that encapsulates the pieces of an algorithm so that subclasses can hook themselves into the computation at any point they want.** This pattern defines the skeleton of an algorithm in a method, deferring some steps to subclass implementations. It enables subclasses to redefine certain steps of the algorithm without changing the algorithm's overall structure.

---

## Real-World Example: Preparing Beverages

### Coffee Preparation Steps

1. **boilWater()**
2. **brewCoffeeGrinds()**
3. **pourInCup()**
4. **addSugarAndMilk()**

### Tea Preparation Steps

1. **boilWater()**
2. **steepTeaBag()**
3. **pourInCup()**
4. **addLemon()**

### Visual Representation: Coffee and Tea Classes

![Caffeine Beverage Template](Caffiene_Beverage.png)

---

## Abstracting the prepareRecipe() Method

**The key insight is that both coffee and tea follow the same overall process, even though some steps differ.** We can create an abstract base class that defines the template method.

### Abstract Base Class: CaffineBeverage

```java
public abstract class CaffineBeverage {

    /**
     * This is the Template Method - it defines the skeleton of the algorithm
     * The final keyword prevents subclasses from overriding this structure
     */
    final void prepareRecipe() {
        boilWater();
        brew();
        pourInCup();
        addCondiments();
    }

    // These are the abstract methods (primitive operations) that subclasses must implement
    abstract void brew();
    abstract void addCondiments();

    // These are concrete methods (hook methods) that can be used by subclasses
    void boilWater() {
        System.out.println("Boiling water...");
    }

    void pourInCup() {
        System.out.println("Pouring into cup...");
    }
}
```

### Concrete Class: Tea

```java
public class Tea extends CaffineBeverage {

    @Override
    public void brew() {
        System.out.println("Steeping the tea bag...");
    }

    @Override
    public void addCondiments() {
        System.out.println("Adding lemon...");
    }
}
```

### Concrete Class: Coffee

```java
public class Coffee extends CaffineBeverage {

    @Override
    public void brew() {
        System.out.println("Dripping coffee through filter...");
    }

    @Override
    public void addCondiments() {
        System.out.println("Adding sugar and milk...");
    }
}
```

### Remote Control Command Example

```java
// Using the template method in a command pattern-style
public class BeverageCommand {
    private CaffineBeverage beverage;

    public BeverageCommand(CaffineBeverage beverage) {
        this.beverage = beverage;
    }

    public void executePrepare() {
        beverage.prepareRecipe();
    }
}

// Client usage
public class CoffeeShop {
    public static void main(String[] args) {
        CaffineBeverage coffee = new Coffee();
        CaffineBeverage tea = new Tea();

        // Using commands
        BeverageCommand coffeeCommand = new BeverageCommand(coffee);
        BeverageCommand teaCommand = new BeverageCommand(tea);

        System.out.println("=== Preparing Coffee ===");
        coffeeCommand.executePrepare();

        System.out.println("\n=== Preparing Tea ===");
        teaCommand.executePrepare();
    }
}
```

---

## Template Method Pattern Definition

**The Template Method Pattern:**

- **Defines the skeleton of an algorithm in a method**, deferring some steps to subclasses
- **Lets subclasses redefine certain steps** of an algorithm without changing the algorithm's structure
- **Promotes code reuse** by extracting common algorithm structure in a base class
- **Uses the `final` keyword** to prevent subclasses from overriding the template method
- **Follows the Hollywood Principle**: "Don't call us, we'll call you"

### Visual Representation: Pattern Structure

![Template Method Pattern](Template_Pattern.png)

---

## Key Benefits

✓ **Code Reuse**: Common algorithm structure is defined once in the abstract class  
✓ **Flexibility**: Subclasses can customize specific steps without changing the overall flow  
✓ **Consistency**: Ensures all subclasses follow the same algorithm structure  
✓ **Encapsulation**: Algorithm details are encapsulated in the template method  
✓ **Single Responsibility**: Each class handles one specific aspect of the algorithm

---

## When to Use Template Method Pattern

- When you have multiple classes with similar algorithms but different implementations
- When you want to avoid code duplication across similar implementations
- When you need to enforce a specific algorithm structure across subclasses
- When implementing frameworks where subclasses fill in specific hooks
