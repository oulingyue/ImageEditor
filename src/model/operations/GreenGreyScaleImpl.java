package model.operations;

import model.Pixel;

/**
 * Grace Ou
 * CS5004 Summer2025
 * Assignment 8 IME
 * This is the GreenGreyScale Operation class on images.
 */
public class GreenGreyScaleImpl extends AbstractGreyScale {

  /**
   * Method that determines what value each of the pixels is going to be for greyscale.
   *
   * @param pixel Pixel, the current pixel
   *              {@return int the value for rgb of the pixel, which is the green in this case}
   */
  @Override
  protected int scaleValue(Pixel pixel) {
    return pixel.getG();
  }
}