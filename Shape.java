public abstract class Shape {

  public abstract double surfaceArea();

  public abstract double volume();

  public  String toString(){
    return "Surface area: " + surfaceArea() + "\n Volume: " +  volume();
  };
}