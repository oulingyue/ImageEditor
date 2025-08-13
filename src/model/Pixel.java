package model;

/**
 * Grace Ou
 * CS5004 Summer2025
 * Assignment 8 IME
 * This is the model.Pixel class used to represent each pixel in an image file.
 */
public class Pixel {
  private final int x;
  private final int y;
  private final int r;
  private final int g;
  private final int b;

  /**
   * This constructor creates the pixel to a certain coordinate with its designated value.
   *
   * @param x int, x-coordinate of pixel
   * @param y int, y-coordinate of pixel
   * @param r int, r-gradient of pixel
   * @param g int, g-gradient of pixel
   * @param b int, b-gradient of pixel
   */
  public Pixel(int x, int y, int r, int g, int b) {
    this.x = x;
    this.y = y;
    this.r = r;
    this.g = g;
    this.b = b;
  }

  /**
   * This is the getter for x-coordinate of a pixel.
   * {@return int, x-coordinate of pixel}
   */
  public int getX() {
    return x;
  }

  /**
   * This is the getter for y-coordinate of a pixel.
   * {@return int, y-coordinate of pixel}
   */
  public int getY() {
    return y;
  }

  /**
   * This is the getter for r-value of a pixel.
   * {@return int, r-value of pixel}
   */
  public int getR() {
    return r;
  }

  /**
   * This is the getter for g-value of a pixel.
   * {@return int, r-value of pixel}
   */
  public int getG() {
    return g;
  }

  /**
   * This is the getter for b-value of a pixel.
   * {@return int, r-value of pixel}
   */
  public int getB() {
    return b;
  }

  /**
   * This returns the string format for the pixel.
   *
   * @return String, the rgb values of the pixel
   */
  @Override
  public String toString() {
    return r + " " + g + " " + b;
  }
}
