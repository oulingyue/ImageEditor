package controller.database;

import model.IImage;

/**
 * Grace Ou
 * CS5004 Summer2025
 * Assignment 9- IME model
 * This is the ImageStorageModel interface for storing all the image models.
 */
public interface ImageStorageModel {
  /**
   * This method adds a new image model in to its database. The file name
   * should be unique to each image saved, corresponding to its image model.
   *
   * @param fileName String, name the image is saved under in the model.
   * @param image    IImage, an image stored in the image model.
   */
  void addImage(String fileName, IImage image);

  /**
   * This method retrieves the image with the given file name.
   *
   * @param fileName String, name the image is saved under in the model.
   *                 {@return the image model corresponding to the input file name}
   * @throws IllegalArgumentException when the filename is not found in the database.
   */
  IImage getImage(String fileName) throws IllegalArgumentException;

  /**
   * This method tells us whether the indicated file exists in the database or not.
   *
   * @param fileName String, name the image is saved under in the model.
   *                 {@return true if model with the input file name exists, false if not.}
   */
  boolean hasImage(String fileName);

  /**
   * This method will delete a image from the database.
   * @param fileName String, name of the image in the database.
   */
  void deleteImage(String fileName);
}
