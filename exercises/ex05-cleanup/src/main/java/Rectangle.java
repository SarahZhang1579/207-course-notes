/** Exercise 5: Checkstyle. */
public class Rectangle {
  private double width;
  private double height;

  /** Constructor method for Rectangle. */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Returns the area of the rectangle.
   *
   * @return the area of the rectangle
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle.
   *
   * @param factor scales the rectangle by this value
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Compares the value of another Rectangle to this one and returns the larger one.
   *
   * @param other the Rectangle this one is being compared to
   */
  public boolean isLargerThan(Rectangle other) {
    if (area() > other.area()) {
      return true;
    } else {
      return false;
    }
  }
}
