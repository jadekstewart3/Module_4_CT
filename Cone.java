import static java.lang.Math.PI;
import static java.lang.Math.pow;
import static java.lang.Math.hypot;

// Models a right circular cone.
public class Cone extends Shape {
  private final double radius;
  private final double height;

  // Stores dimensions used for area and volume calculations.
  public Cone(double radius, double height){
    validateDimensions(radius);
    validateDimensions(height);
    this.radius = radius;
    this.height = height;
  }

  @Override
  public double surfaceArea(){
    // Surface area = base area + lateral area.
    double baseArea = PI * radius * radius;
    double lateralArea = PI * radius * hypot(radius, height);
    return baseArea + lateralArea;
  }

  @Override 
  public double volume(){
    // Volume of a cone: (1/3)πr^2h
    return (1.0 / 3.0) * PI * pow(radius, 2) * height;
  }

  @Override
  public String toString(){
    return "Cone: \n" + super.toString();
  }
}