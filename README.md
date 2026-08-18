# Task 2 – Simple Design Pattern Implementation

## Singleton Design Pattern using Java

### Project Overview

This project demonstrates the implementation of the **Singleton Design Pattern** using Java.

A simple **Weather Dashboard** application is used as the example. The `WeatherService` class is implemented as a Singleton so that only one instance of the service is created and shared throughout the application.

---

## Objective

The objectives of this task are:

- To understand the Singleton Design Pattern.
- To implement the Singleton Design Pattern using Java.
- To demonstrate the pattern using a small application.
- To understand why the design pattern is useful.
- To compare the design with and without the Singleton pattern.

---

## Design Pattern Used

**Singleton Design Pattern**

The Singleton Design Pattern is a creational design pattern that ensures a class has only **one instance** and provides a global access point to that instance.

In this project, the `WeatherService` class is implemented as a Singleton.

---

## Application

**Weather Dashboard**

The Weather Dashboard is a simple application that stores and displays weather information such as:

- City
- Temperature
- Weather condition

The `WeatherService` class manages this information.

The Singleton pattern ensures that only one `WeatherService` object is created during the execution of the application.

---

## Technologies Used

- **Programming Language:** Java
- **Concept:** Object-Oriented Programming
- **Design Pattern:** Singleton
- **IDE:** Visual Studio Code

---

## Singleton Implementation

The Singleton implementation uses three important components.

### 1. Private Static Instance

```java
private static WeatherService instance;
```

This variable stores the single instance of the `WeatherService` class.

### 2. Private Constructor

```java
private WeatherService() {
    System.out.println("WeatherService object created.");
}
```

The constructor is private so that other classes cannot directly create objects using:

```java
new WeatherService();
```

### 3. getInstance() Method

```java
public static WeatherService getInstance() {

    if (instance == null) {
        instance = new WeatherService();
    }

    return instance;
}
```

The `getInstance()` method checks whether an object already exists.

- If no object exists, it creates one.
- If an object already exists, it returns the existing object.

Therefore, only one `WeatherService` object is created.

---

## Demonstration

Two references are created using the Singleton method:

```java
WeatherService weather1 = WeatherService.getInstance();

WeatherService weather2 = WeatherService.getInstance();
```

Both references point to the same object.

This is verified using:

```java
if (weather1 == weather2) {
    System.out.println("Singleton Pattern is working successfully!");
}
```

The `==` operator checks whether both references point to the same object.

---

## How the Application Works

The program first creates a `WeatherService` object using:

```java
WeatherService weather1 = WeatherService.getInstance();
```

Weather information is then stored:

```text
City        : Coimbatore
Temperature : 28.5 °C
Condition   : Partly Cloudy
```

The program then requests another `WeatherService` object:

```java
WeatherService weather2 = WeatherService.getInstance();
```

Instead of creating a new object, the existing object is returned.

The program verifies this using:

```java
weather1 == weather2
```

The result confirms that both references point to the same object.

---

## Complete Program

The complete Java implementation is available in:

**`WeatherDashboard.java`**

The program contains:

- `WeatherService` Singleton class
- Private constructor
- Static `getInstance()` method
- Weather update method
- Weather display method
- Singleton verification
- Main application class

---

## Sample Output

```text
=== Weather Dashboard ===
WeatherService object created.

----- Weather Dashboard -----
City        : Coimbatore
Temperature : 28.5 °C
Condition   : Partly Cloudy

Checking Singleton Pattern...
weather1 and weather2 refer to the SAME object.
Singleton Pattern is working successfully!

Weather displayed using weather1:

----- Weather Dashboard -----
City        : Chennai
Temperature : 32.0 °C
Condition   : Sunny

Notice that the data changed because
weather1 and weather2 are the SAME object.
```

---

## Why Singleton is Useful

The Singleton pattern is useful when an application requires exactly one shared instance of a class.

In the Weather Dashboard application, the `WeatherService` can be shared by different parts of the application instead of creating multiple service objects.

This helps to:

- Control object creation.
- Avoid unnecessary object creation.
- Maintain a single shared instance.
- Provide consistent access to shared data.
- Manage shared services efficiently.

---

## Comparison: Without Singleton vs With Singleton

| Without Singleton | With Singleton |
|---|---|
| Multiple objects can be created | Only one object is created |
| Object creation is not restricted | Object creation is controlled |
| Multiple service instances may exist | One shared service instance exists |
| Direct object creation is possible | Private constructor prevents direct creation |
| Shared state can be harder to manage | Shared state is easier to manage |
| Resources may be unnecessarily duplicated | Resources can be shared |

---

## Advantages

The Singleton pattern provides the following advantages:

1. **Controlled Object Creation**  
   It ensures that only one instance of the class is created.

2. **Single Shared Instance**  
   All parts of the application can access the same object.

3. **Reduced Object Creation**  
   It avoids creating unnecessary objects.

4. **Centralized Access**  
   A common object can be accessed through the `getInstance()` method.

5. **Easy Implementation**  
   Java provides the required class and access-control features to implement Singleton easily.

---

## Limitations

The Singleton pattern also has some limitations:

- It introduces global state into the application.
- It can make unit testing more difficult.
- It should not be used when multiple independent objects are required.
- Care must be taken in multi-threaded applications.

---


---

## Conclusion

The **Singleton Design Pattern** was successfully implemented using Java with a **Weather Dashboard** application.

The implementation demonstrates how a class can restrict object creation to a single instance and provide access to that shared instance through a static method.

The project provides a practical understanding of how design patterns can be used to improve software design and manage shared resources effectively.

---

## Author

**Akshithaa-07**

**Task:** Software Development Internship – Task 2

**Project:** Simple Design Pattern Implementation

**Design Pattern:** Singleton

**Language:** Java
