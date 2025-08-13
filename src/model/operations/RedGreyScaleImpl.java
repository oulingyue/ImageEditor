package model.operations;

import model.Pixel;
import model.operations.AbstractGreyScale;

/**
 * Grace Ou
 * CS5004 Summer2025
 * Assignment 8 IME
 * This is the RedGreyScale Operation class on images.
 */
public class RedGreyScaleImpl extends AbstractGreyScale {

  /**
   * Method that determines what value each of the pixels is going to be for greyscale.
   *
   * @param pixel Pixel, the current pixel
   *              {@return int the value for rgb of the pixel, which is the red in this case}
   */
  @Override
  protected int scaleValue(Pixel pixel) {
    return pixel.getR();
  }
}
