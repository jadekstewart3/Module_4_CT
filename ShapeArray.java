public class ShapeArray{

  // Creates sample shapes and prints their calculated values.
  public static void main(String[] args){
    try{
      Cone cone = new Cone(4.0, 6.3);
      Cylinder cylinder = new Cylinder(2.4, 5.8);
      Sphere sphere = new Sphere(4.5);

      // Polymorphic array of different shape implementations.
      Shape[] shapeArray = { cone, cylinder, sphere };

      for (Shape shape : shapeArray) {
        // Uses each class's toString() override.
        System.out.println(shape);
        System.out.println("-----------------------------");
      }
    } catch (IllegalArgumentException e){
      System.out.println(e.getMessage());
    }
  }
}