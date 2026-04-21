# Singleton Design Pattern (Head First Design Patterns Chapter 5)

![Singleton UML](Singleton.png)

## 📌 Overview

**Singleton** is a creational design pattern that ensures a class has exactly one instance and provides a global point of access to it. This pattern is commonly used for shared resources such as thread pools, database connection pools, logging, configuration settings, caching, and system registries.

> **Why it matters**: Multiple instances in these cases can lead to inconsistent behavior, resource contention, deadlocks, and harder-to-debug state issues.

## ✅ Singleton Goals

- Single instance throughout application life
- Controlled access point (usually a static method)
- Lazy initialization (optional)
- Thread-safe access in multi-threaded environments

## 🧠 Key Principles

- Private constructor to restrict instantiation.
- Static field to hold the single instance.
- Static method to provide access (`getInstance()`).

---

## 1) Basic Lazy Initialization (Not Thread Safe)

```java
public class Singleton {
    private static Singleton singleInstance;

    private Singleton() {
        // private constructor
    }

    public static Singleton getInstance() {
        if (singleInstance == null) {
            singleInstance = new Singleton();
        }
        return singleInstance;
    }
}
```

- **Drawback**: Not safe under concurrent calls; multiple threads may create separate instances.

---

## 2) Thread-Safe Singleton (Synchronized Method)

```java
public class Singleton {
    private static Singleton singleInstance;

    private Singleton() {}

    public static synchronized Singleton getInstance() {
        if (singleInstance == null) {
            singleInstance = new Singleton();
        }
        return singleInstance;
    }
}
```

- Adds `synchronized` to prevent concurrent initialization.
- **Downside**: Each call is synchronized, adding overhead once instance is already created.

---

## 3) Eager Initialization (Thread Safe)

```java
public class Singleton {
    private static final Singleton singleInstance = new Singleton();

    private Singleton() {}

    public static Singleton getInstance() {
        return singleInstance;
    }
}
```

- Instantiates instance at class load time.
- **Tradeoff**: Guaranteed thread-safe, but may instantiate even if never used.

---

## 4) Double-Checked Locking (Lazy + Thread Safe)

```java
public class Singleton {
    private static volatile Singleton singleInstance;

    private Singleton() {}

    public static Singleton getInstance() {
        if (singleInstance == null) {
            synchronized (Singleton.class) {
                if (singleInstance == null) {
                    singleInstance = new Singleton();
                }
            }
        }
        return singleInstance;
    }
}
```

- `volatile` ensures a correctly constructed object is visible to all threads.
- `synchronized` block is exercised only on first initialization.

---

## 5) Enum Singleton (Best Practice in Java)

```java
public enum Singleton {
    UNIQUE_INSTANCE;

    // example method
    public void doSomething() {
        System.out.println("Singleton via enum");
    }
}

public class SingletonClient {
    public static void main(String[] args) {
        Singleton singleton = Singleton.UNIQUE_INSTANCE;
        singleton.doSomething();
    }
}
```

- Enum provides implicit thread safety, serialization safety, and protection from reflection attacks.
- Recommended approach for robust Singleton in Java (Joshua Bloch guidance).

---

## ⚙️ Usage Tips

- Use **eager initialization** if creation is cheap and always needed.
- Use **lazy initialization** or **double-checked locking** for expensive setup.
- Prefer **enum Singleton** to avoid subtle serialization / reflection pitfalls.

## 📚 Summary

The Singleton pattern is a fundamental creational pattern. Apply it when a class must have exactly one instance and a global access point is required. Keep thread-safety and possible initialization cost requirements in mind to choose the correct variant.
