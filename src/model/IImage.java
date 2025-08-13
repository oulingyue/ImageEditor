package model;

import java.awt.image.BufferedImage;
import java.util.List;

/**
 * Grace Ou
 * CS5004 Summer2025
 * Assignment 8 IME
 * This is the model.IImage interface for the images. This is the model for this project.
 */
public interface IImage {
  /**
   * This method changes sets the pixel to a certain its designated value.
   *
   * @param x int, x-coordinate of pixel
   * @param y int, y-coordinate of pixel
   * @param r int, r-gradient of pixel
   * @param g int, g-gradient of pixel
   * @param b int, b-gradient of pixel
   */
  void setPixel(int x, int y, int r, int g, int b);

  /**
   * This is the getter for the current image.
   * {@return List, the current image model}
   */
  List<Pixel> getImage();

  /**
   * This method gets the width of the image.
   * {@return int, width of the image}
   */
  int getWidth();

  /**
   * This method gets the height of the image.
   * {@return int, height of image}
   */
  int getHeight();

  /**
   * This method transforms the model into a buffered Image and retrieves it for the user.
   * {@return bufferedImage of the current model.}
   */
  BufferedImage getBufferedImage();

  /**
   * Method to help track pixel values at a specific coordinate.
   *
   * @param x int x-coordinate of pixel
   * @param y int y-coordinate of pixel
   *          {@return Pixel, the pixel at the indicated coordinate}
   */
  Pixel getPixel(int x, int y);
}
