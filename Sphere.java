import static java.lang.Math.PI;
import static java.lang.Math.pow;

// Models a sphere using a fixed radius.
public class Sphere extends Shape {
  private final double radius;

  // Stores the sphere radius used in calculations.
  public Sphere(double radius){
    validateDimensions(radius);
    this.radius = radius;
  }

  @Override
  public double surfaceArea(){
    // Surface area of a sphere: 4πr^2
    return 4 * PI * pow(radius, 2);
  }

  @Override
  public double volume(){
    // Volume of a sphere: (4/3)πr^3
    return (4.0 / 3.0) * PI * pow(radius, 3);
  }

  @Override
  public String toString() {
    return "Sphere: \n" + super.toString();
  }
}