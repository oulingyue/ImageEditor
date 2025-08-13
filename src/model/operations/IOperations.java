package model.operations;

import model.IImage;

/**
 * Grace Ou
 * CS5004 Summer2025
 * Assignment 8 IME
 * This is the model.operations.IOperations interface for operations for the images.
 */
public interface IOperations {
  /**
   * Method to apply an operation on to the image.
   *
   * @param image model.IImage, the image representation
   * @return model.IImage, the new image after the operation.
   * @throws IllegalArgumentException if image is null.
   */
  IImage apply(IImage image) throws IllegalArgumentException;


}
