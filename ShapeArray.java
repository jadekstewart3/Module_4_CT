public class ShapeArray{

  // Creates sample shapes and prints their calculated values.
  public static void main(String[] args){
    Cone cone = new Cone(25.0, 15.0);
    Cylinder cylinder = new Cylinder(50.0, 35.0);
    Sphere sphere = new Sphere(50.0);

    // Polymorphic array of different shape implementations.
    Shape[] shapeArray = {cone, cylinder, sphere};

    for( Shape shape : shapeArray) {
      // Uses each class's toString() override.
      System.out.println(shape.toString());
      System.out.println("-----------------------------");
    }
  }
}










  
