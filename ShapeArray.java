public class ShapeArray{

  public static void main(String[] args){
    Cone cone = new Cone(25.0, 15.0);
    Cylinder cylinder = new Cylinder(50.0, 35.0);
    Sphere sphere = new Sphere(50.0);
    Shape[] shapeArray = {cone, cylinder, sphere};

    for( Shape shape : shapeArray) {
      System.out.println(shape.toString());
      System.out.println("-----------------------------");
    }
  }
}










  
