package model;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

/**
 * Grace Ou
 * CS5004 Summer2025
 * Assignment 8 IME
 * This is the model.ImageImpl class that stores and sets the image model.
 */
public class ImageImpl implements IImage {
  private final List<Pixel> image;

  /**
   * This is the constructor for an ImageImpl. It takes in no arguments and generates an
   * empty array list.
   */
  public ImageImpl() {
    this.image = new ArrayList<>();
  }

  /**
   * This method changes sets the pixel to a certain its designated value.
   *
   * @param x int, x-coordinate of pixel
   * @param y int, y-coordinate of pixel
   * @param r int, r-gradient of pixel
   * @param g int, g-gradient of pixel
   * @param b int, b-gradient of pixel
   */
  @Override
  public void setPixel(int x, int y, int r, int g, int b) {
    this.image.add(new Pixel(x, y, r, g, b));
  }

  /**
   * This is the getter for the current image.
   *
   * @return List, the current image model
   */
  @Override
  public List<Pixel> getImage() {
    return this.image;
  }

  /**
   * This method gets the width of the image.
   * {@return int width of the current image}
   */
  public int getWidth() {
    int width = 0;
    for (Pixel p : this.image) {
      if (p.getX() > width) {
        width = p.getX();
      }
    }
    return width + 1;
  }

  /**
   * This method gets the height of the image.
   * {@return int height of the current image}
   */
  public int getHeight() {
    int height = 0;
    for (Pixel p : this.image) {
      if (p.getY() > height) {
        height = p.getY();
      }
    }
    return height + 1;
  }

  /**
   * This method transforms the model into a buffered Image and retrieves it for the user.
   * {@return bufferedImage of the current model.}
   */
  public BufferedImage getBufferedImage() {
    BufferedImage image = new BufferedImage(this.getWidth(), this.getHeight()
            ,BufferedImage.TYPE_INT_RGB);
    for (Pixel p : this.image) {
      image.setRGB(p.getX(), p.getY(), new Color(p.getR(), p.getG(), p.getB()).getRGB());
    }
    return image;
  }

  /**
   * Method to help track pixel values at a specific coordinate.
   *
   * @param x int x-coordinate of pixel
   * @param y int y-coordinate of pixel
   *          {@return Pixel, the pixel at the indicated coordinate}
   */
  public Pixel getPixel(int x, int y) throws IllegalArgumentException {
    for (Pixel p : this.image) {
      if (p.getX() == x && p.getY() == y) {
        return new Pixel(p.getX(), p.getY(), p.getR(), p.getG(), p.getB());
      }
    }
    throw new IllegalArgumentException("Pixel not found");
  }
}
