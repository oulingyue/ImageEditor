package model.operations;

import model.Pixel;

/**
 * Grace Ou
 * CS5004 Summer2025
 * Assignment 8 IME
 * This is the IntensityGreyScale Operation class on images.
 */
public class IntensityGreyScaleImpl extends AbstractGreyScale {

  /**
   * Method that determines what value each of the pixels is going to be for greyscale.
   *
   * @param pixel Pixel, the current pixel
   *{@return int the value for rgb of the pixel, which is the average intensity value}
   */
  @Override
  protected int scaleValue(Pixel pixel) {
    return (pixel.getR() + pixel.getB() + pixel.getG()) / 3;
  }
}