package model.operations;

import model.IImage;
import model.ImageImpl;
import model.Pixel;

import static java.lang.Integer.max;

/**
 * Grace Ou
 * CS5004 Summer2025
 * Assignment 8 IME
 * This is the model.operations.DarkenOperationImpl operation class
 * that can be used to darken an image.
 */
public class DarkenOperationImpl implements IOperations {
  private final int amount;

  /**
   * Constructor of a darken-operation with set amount to darken the image.
   *
   * @param amount int amount to darken the image
   */
  public DarkenOperationImpl(int amount) throws IllegalArgumentException {
    if (amount < 0 || amount > 255) {
      throw new IllegalArgumentException("Adjustment must be between 0 and 255");
    }
    this.amount = amount;

  }

  /**
   * Method that applies the darken operation on to the image.
   *
   * @param image model.IImage, the image representation
   * @return model.IImage, the new image after the operation.
   * @throws IllegalArgumentException if image is null.
   */
  @Override
  public IImage apply(IImage image) throws IllegalArgumentException {
    if (image == null) {
      throw new IllegalArgumentException("Image cannot be null");
    }
    IImage darkenedImage = new ImageImpl();
    for (Pixel p : image.getImage()) {
      darkenedImage.setPixel(p.getX(), p.getY(), max(0, p.getR() - amount),
              max(0, p.getG() - amount), max(0, p.getB() - amount));
    }
    return darkenedImage;
  }
}
