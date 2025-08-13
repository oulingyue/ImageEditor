package model.operations;

import model.Pixel;

/**
 * Grace Ou
 * CS5004 Summer2025
 * Assignment 8 IME
 * This is the LumaGreyScale Operation class on images.
 */
public class LumaGreyScaleImpl extends AbstractGreyScale {

  /**
   * Method that determines what value each of the pixels is going to be for greyscale.
   *
   * @param pixel Pixel, the current pixel
   *              {@return int the value for rgb of the pixel, which is the luma value in this case}
   */
  @Override
  protected int scaleValue(Pixel pixel) {
    return (int) Math.round(0.2126 * pixel.getR() + 0.0722 * pixel.getB() + 0.7152 * pixel.getG());
  }
}
