package model.writers;

import model.IImage;

/**
 * Grace Ou
 * CS5004 Summer2025
 * Assignment 8 IME
 * This is the view.IWriter interface that writes the new view of an image.
 */
public interface IImageWriter {

  /**
   * This method appends the new view to an appendable.
   *
   * @param image the image taken
   */
  void write(IImage image);
}
