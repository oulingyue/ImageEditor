package model.operations;

import model.Pixel;

import static java.lang.Integer.max;

/**
 * Grace Ou
 * CS5004 Summer2025
 * Assignment 8 IME
 * This is the ValueGreyScale Operation class on images.
 */
public class ValueGreyScaleImpl extends AbstractGreyScale {

  /**
   * Method that determines what value each of the pixels is going to be for greyscale.
   *
   * @param pixel Pixel, the current pixel
   *              {@return int the value for rgb of the pixel, which is the max value in this case}
   */
  @Override
  protected int scaleValue(Pixel pixel) {
    return max(max(pixel.getR(), pixel.getB()), pixel.getG());
  }
}