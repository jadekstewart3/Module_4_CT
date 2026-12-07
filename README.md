```mermaid
---
title: Shape Hierarchy UML Class Diagram
---
classDiagram
    class Shape {
      <<abstract>>
      +surfaceArea()* double
      +volume()* double
      +toString() String
    }

    class Sphere {
      -double radius
      +Sphere(double radius)
      +surfaceArea() double
      +volume() double
      +toString() String
    }
    Shape <|-- Sphere

    class Cylinder {
      -double radius
      -double height
      +Cylinder(double radius, double height)
      +surfaceArea() double
      +volume() double
      +toString() String
    }
    Shape <|-- Cylinder

    class Cone {
      -double radius
      -double height
      +Cone(double radius, double height)
      +surfaceArea() double
      +volume() double
      +toString() String
    }
    Shape <|-- Cone

    class ShapeArray {
      +main(String[] args)$ void
    }
    ShapeArray ..> Shape : uses
```