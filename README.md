# Cone Properties Calculator (OOP Inheritance & Overriding)

A Java project demonstrating the core Object-Oriented Programming (OOP) concept of **Inheritance**. It models a geometric `Cone` that extends a base `Circle` class to calculate advanced properties like volume and surface area.

## 📋 Problem Description
The application prompts the user to input a cone's base radius and height, then dynamically calculates both its **Volume** and **Total Surface Area** by reusing fields and methods from the parent class.

### 📐 Mathematical Formulas Used:
* **Base Area (from Circle):** $Area = \pi \times r^2$
* **Cone Volume:** $Volume = \frac{1}{3} \times \text{Base Area} \times h$
* **Cone Surface Area:** $Surface\ Area = \text{Base Area} + \pi \times r \times \sqrt{r^2 + h^2}$

---

## 🏗️ Project Architecture & Classes

### 1. `Circle.java` (Parent / Superclass)
* Acts as the foundation representing the base of the cone.
* **Attributes:** Private fields for `radius` and `color`.
* **Methods:** Provides a `getArea()` method to compute the circular base surface.

### 2. `Cone.java` (Child / Subclass)
* Extends `Circle` using the `extends` keyword to inherit its radius and area capabilities.
* **Attributes:** Adds a private `height` field.
* **Method Overriding (`@Override`):** * Overrides `getArea()` to calculate the **total surface area** of the cone instead of just a flat circle.
  * Overrides `toString()` to output full consolidated metrics using `super.getRadius()` and `super.getArea()`.
* **New Methods:** `getVolume()` to compute three-dimensional capacity.

### 3. `TestCone.java` (Driver Class)
* Contains the `main` method.
* Uses `Scanner` to capture custom user inputs for radius and height, instantiates the `Cone` object, and prints the formatted data summary to the console.

---

## 🚀 Sample Runtime Execution Output
```text
***Cone***
--------------
Please, enter the Cone's base radius: 3
Please, enter the Cone's base height: 5
--------------
Cone information :
base radius =3.0, color red, height 5.0, Volume 47.12388980384689, Surface Area: 83.22976079115259
