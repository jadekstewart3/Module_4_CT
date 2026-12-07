import static java.lang.Math.PI;
import static java.lang.Math.pow;

public class Sphere extends Shape {
  private final double radius;

  public Sphere(double radius){
    this.radius = radius;
  }

  @Override
  public double surfaceArea(){
    return 4 * PI * pow(radius, 2);
  }

  @Override
  public double volume(){
    return (4.0 / 3.0) * PI * pow(radius, 3);
  }

  @Override
  public String toString() {
    return "Sphere: \n" + super.toString();
  }
}