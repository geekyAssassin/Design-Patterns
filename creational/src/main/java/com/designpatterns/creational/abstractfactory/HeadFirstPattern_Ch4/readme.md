# Abstract Factory Pattern (Head First Design Patterns Chapter 4)

## Introduction

The key to delicious pizza is fresh, high-quality ingredients. In real-world franchises, some locations may be tempted to substitute inferior ingredients to lower costs and boost margins.

**Problem:** This creates inconsistency in taste and user experience across regions.

![Different pizza styles and outcomes](Different_Pizzas.png)

---

## Ensuring Consistency with Abstract Factory

To guarantee consistent flavor and quality, we use an `AbstractFactory` that produces ingredient families. Each region uses a different ingredient set, but the pizza creation code stays the same.

**Challenge:** Different regions have different definitions for the same component.

- New York sauce = MarinaraSauce
- Chicago sauce = PlumTomatoSauce
- New York crust = ThinCrustDough
- Chicago crust = ThickCrustDough

---

## Family of Ingredients

**Chicago ingredient family**

- `FrozenClams`
- `PlumTomatoSauce`
- `ThickCrustDough`
- `MozzarellaCheese`

**New York ingredient family**

- `FreshClams`
- `MarinaraSauce`
- `ThinCrustDough`
- `ReggianoCheese`

![Ingredient family UML](Ingredients.png)

---

## Building the Ingredient Factory

The ingredient factory is responsible for creating all pizza ingredients in a grouped way.

```java
public interface PizzaIngredientFactory {
    Dough createDough();
    Sauce createSauce();
    Cheese createCheese();
    Clams createClam();
}
```

Implementations:

- `NYPizzaIngredientFactory`
- `ChicagoPizzaIngredientFactory`

![Ingredients Factory class diagram](Ingredients_Factory.png)

---

## Store and Pizza Hierarchy

- `PizzaStore` (abstract): defines `orderPizza()` and `createPizza(type)`
- `NYPizzaStore` and `ChicagoPizzaStore`: concrete implementations
- `Pizza` (abstract): holds reference to `PizzaIngredientFactory` and defines `prepare()`
- `CheesePizza`, `ClamPizza`, `VeggiePizza`: concrete pizza types

![Store and Pizza hierarchy](Store_and_Pizza_Heirarchy.png)

---

## Abstract Factory Method

The Abstract Factory provides an interface for creating a related family of products. By programming to the interface, the code is decoupled from specific factory implementations.

- `PizzaStore` depends on `Pizza` and `PizzaIngredientFactory` abstractions.
- Concrete pizza stores choose concrete ingredient factories and concrete pizza products.

**Key benefit:** Region-specific variations are isolated, while order logic remains stable.

---

## Visual Reference

<picture>
  <source srcset="abstract_factory_canonical.svg" type="image/svg+xml">
  <img src="abstract_factory_canonical.svg" alt="Abstract Factory UML" style="max-width: 100%; height: auto;" />
</picture>

> If your Markdown renderer does not support inline SVG, the image may not display. As an alternative, you can open `abstract_factory_canonical.svg` directly in a browser or convert it to PNG (`convert abstract_factory_canonical.svg abstract_factory_canonical.png`).
