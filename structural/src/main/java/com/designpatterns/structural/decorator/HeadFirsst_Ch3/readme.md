# The Decorator Pattern - Starbuzz Coffee Shop

## Introduction

Let's explore the **Starbuzz Coffee Shop** scenario. We have an **abstract class `Beverage`** which is subclassed by all beverages offered in the coffee shop like **DarkRoast**, **Decaf**, **Espresso**, and **HouseBlend**.

![Beverages Base Classes](Beverages.png)

In addition to your coffee, you can ask for several **condiments** like **steamed milk**, **mocha**, **soy**, and **whip**.

### The Problem with Inheritance Approach

If we use the traditional inheritance approach, we would need to add a `cost()` method to each subclass of Beverage. We would also need methods like `hasSoy()`, `hasMilk()`, `hasWhip()`, etc.

```
// This approach leads to class explosion!
DarkRoastWithMochaWithWhip
DarkRoastWithSoyWithMocha
EspressoWithMilkWithWhip
// ... and many more combinations
```

![Extended Beverage Hierarchy Problem](extended_beverage.png)

## Open-Closed Principle (OCP)

**Classes should be open for extension but closed for modification.**

We need to allow classes to be easily extended to incorporate new behavior without changing or modifying existing code. The **Decorator Pattern** is the perfect solution for this problem.

## The Decorator Pattern

The **Decorator Pattern**:

- **Attaches additional responsibilities to an object dynamically**
- **Provides a flexible alternative to subclassing for extending functionality**
- **Allows behavior to be added to individual objects, either statically or dynamically, without affecting the behavior of other objects**

![Decorator Pattern Overview](Decorator_Pattern.png)

## Constructing Decorator Objects

The construction process is straightforward:

1. **Start with the base beverage**: We create a `DarkRoast` object
2. **Wrap with first condiment**: The customer wants Mocha, so we wrap the `DarkRoast` with a `Mocha` decorator
3. **Wrap with additional condiments**: The customer also wants Whip, so we wrap the `Mocha` with a `Whip` decorator
4. **Calculate total cost**: Call `getCost()` which delegates through the decorator chain

```
DarkRoast darkRoast = new DarkRoast();  // base beverage
Beverage withMocha = new Mocha(darkRoast);  // wrap with mocha
Beverage withWhip = new Whip(withMocha);  // wrap with whip
System.out.println(withWhip.getCost());  // 1.99 + 0.20 + 0.10 = 2.29
```

![Decorator Objects Construction](Decorator_Objects.png)

## Code Implementation

### 1. Abstract Beverage Class

```java
package com.designpatterns.structural.decorator;

/**
 * Abstract Beverage class - represents the component that can be decorated
 */
public abstract class Beverage {
    protected String description = "Unknown Beverage";

    /**
     * Gets the description of the beverage
     * @return description of the beverage
     */
    public String getDescription() {
        return description;
    }

    /**
     * Abstract method to get the cost of the beverage
     * @return cost of the beverage
     */
    public abstract double getCost();
}
```

### 2. Concrete Beverage Classes

#### DarkRoast

```java
package com.designpatterns.structural.decorator;

/**
 * DarkRoast beverage - a dark roasted coffee
 */
public class DarkRoast extends Beverage {

    public DarkRoast() {
        description = "Dark Roast Coffee";
    }

    /**
     * Gets the cost of Dark Roast
     * @return cost = $1.99
     */
    @Override
    public double getCost() {
        return 1.99;
    }
}
```

#### Espresso

```java
package com.designpatterns.structural.decorator;

/**
 * Espresso beverage - a strong Italian coffee
 */
public class Espresso extends Beverage {

    public Espresso() {
        description = "Espresso";
    }

    /**
     * Gets the cost of Espresso
     * @return cost = $1.99
     */
    @Override
    public double getCost() {
        return 1.99;
    }
}
```

#### HouseBlend

```java
package com.designpatterns.structural.decorator;

/**
 * HouseBlend beverage - the house special blend
 */
public class HouseBlend extends Beverage {

    public HouseBlend() {
        description = "House Blend Coffee";
    }

    /**
     * Gets the cost of House Blend
     * @return cost = $0.89
     */
    @Override
    public double getCost() {
        return 0.89;
    }
}
```

#### Decaf

```java
package com.designpatterns.structural.decorator;

/**
 * Decaf beverage - caffeine-free coffee
 */
public class Decaf extends Beverage {

    public Decaf() {
        description = "Decaf Coffee";
    }

    /**
     * Gets the cost of Decaf
     * @return cost = $0.99
     */
    @Override
    public double getCost() {
        return 0.99;
    }
}
```

### 3. Abstract Condiment Decorator Class

```java
package com.designpatterns.structural.decorator;

/**
 * Abstract CondimentDecorator class - extends Beverage to decorate beverages
 * This is the key to the Decorator Pattern
 */
public abstract class CondimentDecorator extends Beverage {

    /**
     * Reference to the beverage being decorated
     */
    protected Beverage beverage;

    /**
     * Abstract method to get description - must be overridden by subclasses
     * @return description of the condiment
     */
    @Override
    public abstract String getDescription();

    /**
     * Abstract method to get cost - must be overridden by subclasses
     * @return cost of the condiment added to the beverage cost
     */
    @Override
    public abstract double getCost();
}
```

### 4. Concrete Condiment Decorator Classes

#### Mocha (Decorator)

```java
package com.designpatterns.structural.decorator;

/**
 * Mocha decorator - adds mocha to the beverage
 */
public class Mocha extends CondimentDecorator {

    /**
     * Constructor that wraps the beverage
     * @param beverage the beverage to be decorated
     */
    public Mocha(Beverage beverage) {
        this.beverage = beverage;
    }

    /**
     * Gets the description by appending mocha to the wrapped beverage
     * @return complete description with mocha
     */
    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Mocha";
    }

    /**
     * Gets the cost by adding mocha cost to the wrapped beverage cost
     * @return total cost = beverage cost + $0.20
     */
    @Override
    public double getCost() {
        return 0.20 + beverage.getCost();
    }
}
```

#### Whip (Decorator)

```java
package com.designpatterns.structural.decorator;

/**
 * Whip decorator - adds whipped cream to the beverage
 */
public class Whip extends CondimentDecorator {

    /**
     * Constructor that wraps the beverage
     * @param beverage the beverage to be decorated
     */
    public Whip(Beverage beverage) {
        this.beverage = beverage;
    }

    /**
     * Gets the description by appending whip to the wrapped beverage
     * @return complete description with whip
     */
    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Whip";
    }

    /**
     * Gets the cost by adding whip cost to the wrapped beverage cost
     * @return total cost = beverage cost + $0.10
     */
    @Override
    public double getCost() {
        return 0.10 + beverage.getCost();
    }
}
```

#### SteamedMilk (Decorator)

```java
package com.designpatterns.structural.decorator;

/**
 * SteamedMilk decorator - adds steamed milk to the beverage
 */
public class SteamedMilk extends CondimentDecorator {

    /**
     * Constructor that wraps the beverage
     * @param beverage the beverage to be decorated
     */
    public SteamedMilk(Beverage beverage) {
        this.beverage = beverage;
    }

    /**
     * Gets the description by appending steamed milk to the wrapped beverage
     * @return complete description with steamed milk
     */
    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Steamed Milk";
    }

    /**
     * Gets the cost by adding steamed milk cost to the wrapped beverage cost
     * @return total cost = beverage cost + $0.10
     */
    @Override
    public double getCost() {
        return 0.10 + beverage.getCost();
    }
}
```

#### Soy (Decorator)

```java
package com.designpatterns.structural.decorator;

/**
 * Soy decorator - adds soy milk to the beverage
 */
public class Soy extends CondimentDecorator {

    /**
     * Constructor that wraps the beverage
     * @param beverage the beverage to be decorated
     */
    public Soy(Beverage beverage) {
        this.beverage = beverage;
    }

    /**
     * Gets the description by appending soy to the wrapped beverage
     * @return complete description with soy
     */
    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Soy";
    }

    /**
     * Gets the cost by adding soy cost to the wrapped beverage cost
     * @return total cost = beverage cost + $0.15
     */
    @Override
    public double getCost() {
        return 0.15 + beverage.getCost();
    }
}
```

## Real-World Usage Example

```java
// Create a dark roast coffee
Beverage beverage = new DarkRoast();

// Add mocha
beverage = new Mocha(beverage);

// Add whip
beverage = new Whip(beverage);

// Add steamed milk
beverage = new SteamedMilk(beverage);

// Print final description and cost
System.out.println(beverage.getDescription());
// Output: Dark Roast Coffee, Mocha, Whip, Steamed Milk

System.out.println("Cost: $" + beverage.getCost());
// Output: Cost: $2.49 (1.99 + 0.20 + 0.10 + 0.10)
```

## Final Beverage Structure

![Final Beverage Class Diagram](final_beverage.png)

## Benefits of the Decorator Pattern

✓ **Flexibility**: Add responsibilities to objects at runtime
✓ **More maintainable**: Follows the Open-Closed Principle
✓ **Avoids class explosion**: No need for DarkRoastWithMochaWithWhip classes
✓ **Single Responsibility**: Each class has one reason to change
✓ **Composable**: Mix and match decorators easily
✓ **Testable**: Easy to unit test individual decorators
