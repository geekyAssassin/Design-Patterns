# Iterator Design Pattern - Head First Chapter 9

## Introduction

**Objectville Diner and Objectville Pancake House Hotels are merging.** They are using the pancake menu for breakfast and the diner menu for lunch. However, the two menus have different implementations that make them difficult to work with together.

### MenuItem Class

The `MenuItem` class represents a single menu item:

![MenuItem Class Diagram](MenuItem.png)

```java
public class MenuItem {
    private String name;
    private String description;
    private boolean vegetarian;
    private double price;

    public MenuItem(String name, String description, boolean vegetarian, double price) {
        this.name = name;
        this.description = description;
        this.vegetarian = vegetarian;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }

    public boolean isVegetarian() {
        return vegetarian;
    }
}
```

### Conflicting Menu Implementations

The two menus use different data structures, making them difficult to work with:

![Pancake and Diner Menu Structure](pancake_and_diner.png)

**PancakeHouseMenu** uses a `List<MenuItem>`:

```java
public class PancakeHouseMenu {
    private List<MenuItem> menuItems;

    public PancakeHouseMenu() {
        menuItems = new ArrayList<>();
        addItem("Butterworth Stack", "Pancakes with butter", true, 2.99);
        addItem("Belgian Waffles", "Belgian waffles with fresh berries", true, 3.99);
        addItem("French Toast", "Thick slices of French toast", true, 3.99);
        addItem("Blueberry Pancakes", "Fresh blueberry pancakes", true, 3.49);
    }

    private void addItem(String name, String description, boolean isVegetarian, double price) {
        menuItems.add(new MenuItem(name, description, isVegetarian, price));
    }

    public List<MenuItem> getMenuItems() {
        return menuItems;
    }
}
```

**DinerMenu** uses an array (`MenuItem[]`):

```java
public class DinerMenu {
    static final int MAX_ITEMS = 6;
    private int numberOfItems = 0;
    private MenuItem[] menuItems;

    public DinerMenu() {
        menuItems = new MenuItem[MAX_ITEMS];
        addItem("Vegetarian BLT", "Bacon, lettuce, tomato with fresh guac", true, 3.99);
        addItem("BLT", "Bacon, lettuce, tomato sandwich", false, 2.99);
        addItem("Soup of the Day", "Creamy clam chowder", false, 3.99);
        addItem("Hotdog", "A hot dog with sauerkraut", false, 3.05);
    }

    private void addItem(String name, String description, boolean isVegetarian, double price) {
        if (numberOfItems >= MAX_ITEMS) {
            System.out.println("Menu is full!");
        } else {
            menuItems[numberOfItems] = new MenuItem(name, description, isVegetarian, price);
            numberOfItems++;
        }
    }

    public MenuItem[] getMenuItems() {
        return menuItems;
    }
}
```

---

## The Problem

**We need to implement a client that can work with both menus and print them in a unified way**, without needing to know the internal structure of each menu.

![The Waitress Problem](Waitress.png)

### The Naive Approach (Problematic)

```java
public class Waitress {
    public void printMenus() {
        PancakeHouseMenu pancakeMenus = new PancakeHouseMenu();
        DinerMenu dinerMenus = new DinerMenu();

        // Get breakfast items
        List<MenuItem> breakfastItems = pancakeMenus.getMenuItems();
        for (int i = 0; i < breakfastItems.size(); i++) {
            MenuItem menuItem = breakfastItems.get(i);
            System.out.println(menuItem.getName() + " -- " + menuItem.getPrice());
            System.out.println("   " + menuItem.getDescription());
            if (menuItem.isVegetarian()) {
                System.out.println(" (v)");
            }
        }

        System.out.println("\n Lunch Menu");

        // Get lunch items
        MenuItem[] lunchMenus = dinerMenus.getMenuItems();
        for (int i = 0; i < lunchMenus.length; i++) {
            MenuItem menuItem = lunchMenus[i];
            if (menuItem != null) {
                System.out.println(menuItem.getName() + " -- " + menuItem.getPrice());
                System.out.println("   " + menuItem.getDescription());
                if (menuItem.isVegetarian()) {
                    System.out.println(" (v)");
                }
            }
        }
    }
}
```

**Problems with this approach:**

- Code duplication for printing each menu
- Tight coupling to the specific data structures (List and array)
- Difficult to maintain if menu implementations change
- Not extensible for new menu types

---

## Solution: Encapsulating the Iteration

**We can use the Iterator Pattern to encapsulate the iteration logic**, allowing the client to traverse elements without knowing the underlying structure.

### Creating Iterator Interfaces

First, define a custom `Iterator` interface:

```java
public interface Iterator<E> {
    boolean hasNext();
    E next();
}
```

### Implementing Concrete Iterators

**PancakeMenuIterator** - for ArrayList-based menu:

```java
public class PancakeMenuIterator implements Iterator<MenuItem> {
    private List<MenuItem> items;
    private int position = 0;

    public PancakeMenuIterator(List<MenuItem> items) {
        this.items = items;
    }

    @Override
    public boolean hasNext() {
        return position < items.size();
    }

    @Override
    public MenuItem next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more items in the menu");
        }
        MenuItem menuItem = items.get(position);
        position++;
        return menuItem;
    }
}
```

**DinerMenuIterator** - for array-based menu:

```java
public class DinerMenuIterator implements Iterator<MenuItem> {
    private MenuItem[] items;
    private int position = 0;

    public DinerMenuIterator(MenuItem[] items) {
        this.items = items;
    }

    @Override
    public boolean hasNext() {
        return position < items.length && items[position] != null;
    }

    @Override
    public MenuItem next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more items in the menu");
        }
        MenuItem menuItem = items[position];
        position++;
        return menuItem;
    }
}
```

### Adding Iterator Creation Methods to Menus

Update **PancakeHouseMenu**:

```java
public class PancakeHouseMenu {
    private List<MenuItem> menuItems;

    public PancakeHouseMenu() {
        menuItems = new ArrayList<>();
        addItem("Butterworth Stack", "Pancakes with butter", true, 2.99);
        addItem("Belgian Waffles", "Belgian waffles with fresh berries", true, 3.99);
        addItem("French Toast", "Thick slices of French toast", true, 3.99);
        addItem("Blueberry Pancakes", "Fresh blueberry pancakes", true, 3.49);
    }

    private void addItem(String name, String description, boolean isVegetarian, double price) {
        menuItems.add(new MenuItem(name, description, isVegetarian, price));
    }

    public Iterator<MenuItem> createIterator() {
        return new PancakeMenuIterator(menuItems);
    }
}
```

Update **DinerMenu**:

```java
public class DinerMenu {
    static final int MAX_ITEMS = 6;
    private int numberOfItems = 0;
    private MenuItem[] menuItems;

    public DinerMenu() {
        menuItems = new MenuItem[MAX_ITEMS];
        addItem("Vegetarian BLT", "Bacon, lettuce, tomato with fresh guac", true, 3.99);
        addItem("BLT", "Bacon, lettuce, tomato sandwich", false, 2.99);
        addItem("Soup of the Day", "Creamy clam chowder", false, 3.99);
        addItem("Hotdog", "A hot dog with sauerkraut", false, 3.05);
    }

    private void addItem(String name, String description, boolean isVegetarian, double price) {
        if (numberOfItems >= MAX_ITEMS) {
            System.out.println("Menu is full!");
        } else {
            menuItems[numberOfItems] = new MenuItem(name, description, isVegetarian, price);
            numberOfItems++;
        }
    }

    public Iterator<MenuItem> createIterator() {
        return new DinerMenuIterator(menuItems);
    }
}
```

![Iterator Pattern Structure](Iterators.png)

---

## Refactored Waitress Class

Now the **Waitress** class can work with both menus uniformly:

```java
public class Waitress {
    private PancakeHouseMenu pancakeHouseMenu;
    private DinerMenu dinerMenu;

    public Waitress(PancakeHouseMenu pancakeHouseMenu, DinerMenu dinerMenu) {
        this.pancakeHouseMenu = pancakeHouseMenu;
        this.dinerMenu = dinerMenu;
    }

    public void printMenu() {
        System.out.println("\nBREAKFAST MENU");
        Iterator<MenuItem> pancakeIterator = pancakeHouseMenu.createIterator();
        printMenu(pancakeIterator);

        System.out.println("\nLUNCH MENU");
        Iterator<MenuItem> dinerIterator = dinerMenu.createIterator();
        printMenu(dinerIterator);
    }

    private void printMenu(Iterator<MenuItem> iterator) {
        while (iterator.hasNext()) {
            MenuItem menuItem = iterator.next();
            System.out.print(menuItem.getName() + ", ");
            System.out.print(menuItem.getPrice() + " -- ");
            System.out.println(menuItem.getDescription());
            if (menuItem.isVegetarian()) {
                System.out.println("   (v)");
            }
        }
    }
}
```

![Final Waitress Class](Final_Waitress.png)

---

## Using Java's Built-in Iterator Interface

**We can simplify this further by implementing Java's standard `java.util.Iterator` interface:**

Update **PancakeMenuIterator**:

```java
import java.util.Iterator;

public class PancakeMenuIterator implements Iterator<MenuItem> {
    private List<MenuItem> items;
    private int position = 0;

    public PancakeMenuIterator(List<MenuItem> items) {
        this.items = items;
    }

    @Override
    public boolean hasNext() {
        return position < items.size();
    }

    @Override
    public MenuItem next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more items in the menu");
        }
        MenuItem menuItem = items.get(position);
        position++;
        return menuItem;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Menu items cannot be removed");
    }
}
```

Update **PancakeHouseMenu** to use Java's Iterator:

```java
public class PancakeHouseMenu {
    private List<MenuItem> menuItems;

    public PancakeHouseMenu() {
        menuItems = new ArrayList<>();
        addItem("Butterworth Stack", "Pancakes with butter", true, 2.99);
        addItem("Belgian Waffles", "Belgian waffles with fresh berries", true, 3.99);
        addItem("French Toast", "Thick slices of French toast", true, 3.99);
        addItem("Blueberry Pancakes", "Fresh blueberry pancakes", true, 3.49);
    }

    private void addItem(String name, String description, boolean isVegetarian, double price) {
        menuItems.add(new MenuItem(name, description, isVegetarian, price));
    }

    public Iterator<MenuItem> createIterator() {
        return menuItems.iterator();
    }
}
```

---

## Iterator Pattern Definition

![Iterator Pattern Concept](General_Iterator_Pattern.png)

### Intent

**The Iterator Pattern provides a way to access the elements of an aggregate object sequentially without exposing its underlying representation.**

### Key Benefits

- **Abstraction**: Hides the internal structure of collections from clients
- **Uniform Access**: All collections can be accessed through a common interface
- **Loose Coupling**: Client code is decoupled from collection implementations
- **Extensibility**: Easy to add new collection types without modifying client code

### Participants

- **Aggregate**: An interface that defines how to create an Iterator (e.g., `Menu`)
- **ConcreteAggregate**: Implements the Aggregate interface (e.g., `PancakeHouseMenu`, `DinerMenu`)
- **Iterator**: An interface that defines methods to traverse a collection (e.g., `java.util.Iterator<T>`)
- **ConcreteIterator**: Implements the Iterator interface for a specific Aggregate (e.g., `PancakeMenuIterator`, `DinerMenuIterator`)

### Usage Pattern

```java
// Client code that works with any collection
Iterator<MenuItem> iterator = menu.createIterator();
while (iterator.hasNext()) {
    MenuItem item = iterator.next();
    // Process item
}
```

---

## Summary

The **Iterator Pattern** is essential for providing a standardized way to traverse different collection types. In the Objectville scenario, it allows the Waitress to print menus without worrying about whether they are stored in a List, array, or any other structure.
