package model.operations;

import model.IImage;
import model.ImageImpl;
import model.Pixel;


/**
 * Grace Ou
 * CS5004 Summer2025
 * Assignment 8 IME
 * This is the Abstract class for greyscale operations on images.
 */
public abstract class AbstractGreyScale implements IOperations {

  /**
   * Method to apply an operation on to the image.
   *
   * @param image model.IImage, the image representation
   *              {@return model.IImage, the new image after the operation.}
   */
  @Override
  public IImage apply(IImage image) throws IllegalArgumentException {
    if (image == null) {
      throw new IllegalArgumentException("Image cannot be null");
    }
    IImage greyScaleImage = new ImageImpl();
    for (Pixel p : image.getImage()) {
      greyScaleImage.setPixel(p.getX(), p.getY(), scaleValue(p), scaleValue(p), scaleValue(p));
    }
    return greyScaleImage;
  }

  /**
   * Method that determines what value each of the pixels is going to be for greyscale.
   *
   * @param pixel Pixel, the current pixel
   *              {@return int the value for rgb of the pixel}
   */
  protected int scaleValue(Pixel pixel) {
    return 0;
  }
}
