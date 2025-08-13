package model.operations;

import model.IImage;
import model.ImageImpl;
import model.Pixel;

import static java.lang.Integer.min;

/**
 * Grace Ou
 * CS5004 Summer2025
 * Assignment 8 IME
 * This is the model.operations.BrightenOperationImpl operation
 * class that can be used to brighten an image.
 */
public class BrightenOperationImpl implements IOperations {
  private final int amount;

  /**
   * Constructor of a brighten-operation with set amount to brighten the image.
   *
   * @param amount int amount to brighten the image
   */
  public BrightenOperationImpl(int amount) throws IllegalArgumentException {
    if (amount < 0 || amount > 255) {
      throw new IllegalArgumentException("Adjustment must be between 0 and 255");
    }
    this.amount = amount;
  }

  /**
   * Method to apply the brightened operation on to the image.
   *
   * @param image model.IImage, the image representation
   * @return model.IImage, the new image after brightening to a set degree.
   */
  @Override
  public IImage apply(IImage image) throws IllegalArgumentException {
    IImage brightenedImage = new ImageImpl();
    for (Pixel p : image.getImage()) {
      brightenedImage.setPixel(p.getX(), p.getY(), min(255, p.getR() + amount),
              min(255, p.getG() + amount), min(255, p.getB() + amount));
    }
    return brightenedImage;
  }
}
