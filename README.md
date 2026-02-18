# ☕ Java Cafe POS System

A student-led project demonstrating the implementation of the **Four Pillars of Object-Oriented Programming (OOP)** within a Java Swing environment.

## 📋 Project Overview

This application simulates a Point of Sale (POS) system for a local coffee shop. It allows a user to:

* Select items from a dynamic menu.
* View real-time order calculations in a table.
* Apply business logic (discounts and size modifiers).
* Save physical transaction records to a local file.

## 🛠️ OOP Implementation Breakdown

The project is structured to highlight the core concepts of Object-Oriented Programming as follows:

### 1. Abstraction

* **`MenuItem.java`**: Uses an `abstract` class to define the shared structure of products. It hides the specific logic of "how" a category name is retrieved or "how" a price is calculated until the subclasses implement them.
* **`FileHandler.java`**: Encapsulates the complex logic of file I/O. The GUI simply calls a method, remaining "abstracted" away from the details of `PrintWriter` and `FileWriter`.

### 2. Encapsulation

* Data protection is maintained by setting fields like `name` and `basePrice` to `private`.
* Access to these variables is strictly controlled through `public` getters, preventing external classes from modifying the pricing or naming logic directly.

### 3. Inheritance

* **`Coffee` & `Pastry`**: These classes inherit from `MenuItem`, allowing for code reuse of the base constructor and attributes.
* **`CoffeeShopGUI`**: This class inherits from `javax.swing.JFrame`, giving it all the properties of a standard windowed application.

### 4. Polymorphism

* **Dynamic Method Binding**: Even though we store items in a generic `List<MenuItem>`, the program knows at runtime whether to execute the coffee-specific price calculation (with size multipliers) or the pastry-specific one.
* **Interface Usage**: The `Discountable` interface allows us to treat different objects as "things that can be discounted" regardless of their specific type.

## 🚀 How to Run

### Prerequisites

* Java Development Kit (JDK) 8 or higher.

### Compilation

Open your terminal in the project folder and run:

```bash
javac MenuItem.java FileHandler.java CoffeeShopGUI.java
