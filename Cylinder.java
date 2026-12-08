import static java.lang.Math.PI;
import static java.lang.Math.pow;

// Models a right circular cylinder.
public class Cylinder extends Shape{
  private final double radius;
  private final double height;

  // Stores dimensions used for area and volume calculations.
  public Cylinder(double radius, double height){
    validateDimensions(radius);
    validateDimensions(height);
    this.radius = radius;
    this.height = height;
  }

  @Override
  public double surfaceArea(){
    // Surface area of a cylinder: 2πrh + 2πr^2
    return 2 * PI * radius * height + 2 * PI * pow(radius, 2);
  }

  @Override 
  public double volume(){
    // Volume of a cylinder: πr^2h
    return PI * pow(radius, 2) * height;
  }

  @Override
  public String toString() {
    return "Cylinder: \n" + super.toString();
  }
}