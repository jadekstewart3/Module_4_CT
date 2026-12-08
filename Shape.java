public abstract class Shape {

  public abstract double surfaceArea();
  // Returns total surface area for a 3D shape.

  public abstract double volume();
  // Returns volume for a 3D shape.

  public String toString(){
    // Shared text representation used by concrete shape classes.
    return String.format("Surface area: %.2f%nVolume: %.2f", surfaceArea(), volume());
  };

  protected void validateDimensions(double dimension){
    if(dimension <= 0){
      throw new IllegalArgumentException(getClass().getSimpleName() + ": " + "Shape dimensions must be greater than 0, got: " + dimension);
    }
  }
}