# Factory Method (Head First Design Patterns - Chapter 4)

## Introduction

Whenever there is a set of related concrete classes, we often end up coding like this:

```java
Duck duck;
if (picnic) {
    duck = new MallardDuck();
} else if (hunting) {
    duck = new DecoyDuck();
} else if (inBathTub) {
    duck = new RubberDuck();
}
```

That code depends on concrete classes. If you add a new kind of `Duck`, you have to modify the `if/else` chain.

**By coding to an interface, code can be insulated from many changes that might happen to a system down the road.** When code is written to an interface, it can work with any new class implementing that interface.

However, when code makes direct use of concrete classes, it will likely need to change as new concrete classes are added. This means the code is **not closed for modification** (it violates the Open/Closed Principle).

## Let's dig deeper (Pizza example)

```java
Pizza orderPizza(String type) {
    Pizza pizza;
    if (type.equals("cheese")) {
        pizza = new CheesePizza();
    } else if (type.equals("greek")) {
        pizza = new GreekPizza();
    } else if (type.equals("pepperoni")) {
        pizza = new PepperoniPizza();
    }

    pizza.prepare();
    pizza.bake();
    pizza.cut();
    pizza.box();
    return pizza;
}
```

If we later add trendy pizzas such as `VeggiePizza` or `ClamPizza`, we would keep adding more `else if` branches to `orderPizza()`.

Clearly, the part of the code that decides **which concrete class to instantiate** is polluting the business flow and preventing the method from being closed for modification.

![Iteration 1: Concrete pizza creation](./images/iteration1.png)

## Encapsulating object creation (Simple Factory)

We can move the object-creation logic into a separate object whose sole responsibility is to create pizzas. This object is called a **factory**.

```java
public class SimplePizzaFactory {
    public Pizza createPizza(String type) {
        Pizza pizza = null;
        if (type.equals("cheese")) {
            pizza = new CheesePizza();
        } else if (type.equals("greek")) {
            pizza = new GreekPizza();
        } else if (type.equals("pepperoni")) {
            pizza = new PepperoniPizza();
        }
        return pizza;
    }
}

class PizzaStore {
    private SimplePizzaFactory factory;

    public PizzaStore(SimplePizzaFactory factory) {
        this.factory = factory;
    }

    Pizza orderPizza(String type) {
        Pizza pizza = factory.createPizza(type);
        pizza.prepare();
        pizza.bake();
        pizza.cut();
        pizza.box();
        return pizza;
    }
}
```

> **Note:** Some designs use a static method to define a simple factory. This is called a _static factory_. You do not need to instantiate the factory object, but the disadvantage is that you cannot subclass and change the behavior of the creation method.

![Iteration 2: Simple factory](./images/iteration2.png)

## Franchising the store (Factory Method)

What if you want to franchise the pizza store for different regions?

- **NY**: thin crust, tasty sauce, little cheese
- **Chicago**: thick crust, rich sauce, tons of cheese

To support multiple franchises, we can use the **Factory Method Pattern**. The idea is to define a `PizzaStore` base class with a `createPizza()` factory method, and let each franchise subclass provide its own creation logic.

This lets each franchise localize the pizza-making logic and still reuse the shared `orderPizza()` process.

![Iteration 3: Factory Method / Franchise variations](./images/iteration3.png)

## Factory Pattern (Key ideas)

- **Encapsulates object creation** by letting subclasses decide what objects to create.
- The **creator** defines an interface (the factory method) for creating objects.
- **Concrete creators** override the factory method to instantiate concrete products.
- Client code works with the **abstract product type**, so it doesn't need to change when new products are introduced.

For example, in this pattern:

- `PizzaStore` is the **creator**.
- `createPizza()` is the **factory method**.
- Each concrete `PizzaStore` subclass creates region-specific `Pizza` objects.

![Factory Pattern diagram](./images/factory_pattern.png)
