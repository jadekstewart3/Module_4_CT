import static java.lang.Math.PI;
import static java.lang.Math.pow;

public class Cylinder extends Shape{
  private final double radius;
  private final double height;

  public Cylinder(double radius, double height){
    this.radius = radius;
    this.height = height;
  }

  @Override
  public double surfaceArea(){
    return 2 * PI * radius * height + 2 * PI * pow(radius, 2);
  }

  @Override 
  public double volume(){
    return PI * pow(radius, 2) * height;
  }

  @Override
  public String toString() {
    return "Cylinder: \n" + super.toString();
  }
}