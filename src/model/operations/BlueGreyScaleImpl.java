package model.operations;

import model.Pixel;

/**
 * Grace Ou
 * CS5004 Summer2025
 * Assignment 8 IME
 * This is the BlueGreyScale Operation class on images.
 */
public class BlueGreyScaleImpl extends AbstractGreyScale {

  /**
   * Method that determines what value each of the pixels is going to be for greyscale.
   *
   * @param pixel Pixel, the current pixel
   *              {@return int the value for rgb of the pixel, which is the blue in this case}
   */
  @Override
  protected int scaleValue(Pixel pixel) {
    return pixel.getB();
  }
}
