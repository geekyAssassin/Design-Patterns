# Composite Pattern - Menu Management System

## Introduction

Just like **Iterators**, when we have to support not only a menu, but **menus within menus**, we need a more flexible solution. It would be nice if we could make the dessert menu as an element of the diner menu, but that won't work with the current implementation.

We want something like this:

![Menu Hierarchy](Menus.png)

## Composite Pattern

The **Composite Pattern** allows you to:

- **Compose objects into tree structures** to represent part-whole hierarchies
- **Treat individual objects and compositions of objects uniformly**
- Build complex structures from simple components

### Pattern Structure

![Composite Pattern Structure](General_Composite_Pattern.png)

---

## Implementation

### MenuComponent (Abstract Base Class)

The abstract `MenuComponent` class serves as the common interface for both leaf (`MenuItem`) and composite (`Menu`) objects.

```java
public abstract class MenuComponent {

    // Composite operations (add, remove, getChild)
    public void add(MenuComponent menuComponent) {
        throw new UnsupportedOperationException("add() not supported");
    }

    public void remove(MenuComponent menuComponent) {
        throw new UnsupportedOperationException("remove() not supported");
    }

    public MenuComponent getChild(int i) {
        throw new UnsupportedOperationException("getChild() not supported");
    }

    // Leaf operations (getters and print)
    public String getName() {
        throw new UnsupportedOperationException("getName() not supported");
    }

    public String getDescription() {
        throw new UnsupportedOperationException("getDescription() not supported");
    }

    public double getPrice() {
        throw new UnsupportedOperationException("getPrice() not supported");
    }

    public boolean isVegetarian() {
        throw new UnsupportedOperationException("isVegetarian() not supported");
    }

    public void print() {
        throw new UnsupportedOperationException("print() not supported");
    }
}
```

### MenuItem (Leaf Component)

The `MenuItem` class represents individual menu items with properties like name, description, price, and vegetarian status.

```java
public class MenuItem extends MenuComponent {
    private String name;
    private String description;
    private double price;
    private boolean vegetarian;

    public MenuItem(String name, String description, double price, boolean vegetarian) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.vegetarian = vegetarian;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public boolean isVegetarian() {
        return vegetarian;
    }

    @Override
    public void print() {
        System.out.print("  " + getName());
        if (isVegetarian()) {
            System.out.print("(v)");
        }
        System.out.println(", " + getPrice());
        System.out.println("     -- " + getDescription());
    }
}
```

### Menu (Composite Component)

The `Menu` class represents a menu that can contain other `MenuComponent` objects (both `MenuItem` and other `Menu` objects).

```java
import java.util.ArrayList;
import java.util.Iterator;

public class Menu extends MenuComponent {
    private ArrayList<MenuComponent> menuComponents = new ArrayList<>();
    private String name;
    private String description;

    public Menu(String name, String description) {
        this.name = name;
        this.description = description;
    }

    @Override
    public void add(MenuComponent menuComponent) {
        menuComponents.add(menuComponent);
    }

    @Override
    public void remove(MenuComponent menuComponent) {
        menuComponents.remove(menuComponent);
    }

    @Override
    public MenuComponent getChild(int i) {
        return menuComponents.get(i);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public void print() {
        System.out.print("\n" + getName());
        System.out.println(", " + getDescription());
        System.out.println("---------------------");

        Iterator<MenuComponent> iterator = menuComponents.iterator();
        while (iterator.hasNext()) {
            MenuComponent menuComponent = iterator.next();
            menuComponent.print();
        }
    }
}
```

---

## Usage - Waitress Class

The **Waitress** class interacts with the `MenuComponent` interface to traverse the entire menu structure, treating both individual items and menus uniformly.

![Waitress Usage](waitress.png)

```java
public class Waitress {
    private MenuComponent allMenus;

    public Waitress(MenuComponent allMenus) {
        this.allMenus = allMenus;
    }

    public void printMenu() {
        allMenus.print();
    }
}
```

---

## Key Benefits of the Composite Pattern

✓ **Unified Interface** - Clients can treat individual items and collections uniformly  
✓ **Tree Structure** - Easy to build complex hierarchies like nested menus  
✓ **Flexibility** - Easy to add new component types  
✓ **Recursive Composition** - Menus can contain other menus without limit
