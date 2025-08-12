# Shape Polymorphism (OOP in Java)

##  Overview
This Java program demonstrates **polymorphism** using a base class `Shape` and derived classes `Circle`, `Square`, and `Triangle`.  
Each derived class overrides the `draw` method. An array of `Shape` objects calls the correct `draw` method dynamically.

---

##  Features
- Base class `Shape` with a generic `draw` method.
- Derived classes override `draw` to provide specific implementations.
- Demonstrates runtime polymorphism through an array of base class references.

---

##  Technologies Used
- **Java** (JDK 8 or higher)

---

##  Code

### Shape.java
```java
public class Shape {
    public void draw() {
        System.out.println("Drawing a shape");
    }
}
