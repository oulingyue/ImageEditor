package controller.database;

import java.awt.geom.NoninvertibleTransformException;
import java.util.HashMap;
import java.util.Map;

import model.IImage;

/**
 * Grace Ou
 * CS5004 Summer2025
 * Assignment 9- IME model
 * This is the ImageDatabase class for storing all the image models.
 */
public class ImageDatabase implements ImageStorageModel {
  private final Map<String, IImage> imageMaps;
  private String currentImageName;

  public ImageDatabase() {
    this.imageMaps = new HashMap<>();
    this.currentImageName = null;
  }

  /**
   * This method adds a new image model in to its database. The file name
   * should be unique to each image saved, corresponding to its image model.
   *
   * @param fileName String, name the image is saved under in the model.
   * @param image    IImage, an image stored in the image model.
   */
  @Override
  public void addImage(String fileName, IImage image) {
    imageMaps.put(fileName, image);
  }

  /**
   * This method retrieves the image with the given file name.
   *
   * @param fileName String, name the image is saved under in the model.
   *                 {@return the image model corresponding to the input file name}
   * @throws IllegalArgumentException when the filename is not found in the database.
   */
  @Override
  public IImage getImage(String fileName) throws IllegalArgumentException {
    if (fileName == null || !imageMaps.containsKey(fileName)) {
      throw new IllegalArgumentException("file name not found.");
    }
    return imageMaps.get(fileName);
  }

  /**
   * This method tells us whether the indicated file exists in the database or not.
   *
   * @param fileName String, name the image is saved under in the model.
   * {@return true if model with the input file name exists, false if not}
   */
  @Override
  public boolean hasImage(String fileName) {
    return imageMaps.containsKey(fileName);
  }

  /**
   * This method will delete a image from the database.
   * @param imageName String, name of the image in the database.
   */
  public void deleteImage(String imageName) throws IllegalArgumentException {
    if (imageName == null || !imageMaps.containsKey(imageName)) {
      throw new IllegalArgumentException("image name not found.");
    }
    imageMaps.remove(imageName);
  }
}
