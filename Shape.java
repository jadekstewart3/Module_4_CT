public abstract class Shape {

  public abstract double surfaceArea();
  // Returns total surface area for a 3D shape.

  public abstract double volume();
  // Returns volume for a 3D shape.

  public  String toString(){
    // Shared text representation used by concrete shape classes.
    return "Surface area: " + surfaceArea() + "\n Volume: " +  volume();
  };
}