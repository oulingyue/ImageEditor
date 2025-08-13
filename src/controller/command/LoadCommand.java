package controller.command;

import java.io.IOException;

import controller.database.ImageDatabase;
import model.readers.PpmReaderImpl;
import model.readers.StandardImageReaderImpl;

/**
 * Grace Ou
 * CS5004 Summer2025
 * Assignment 9 MIME
 * This is the command for the load operation on the model.
 */
public class LoadCommand implements ICommand {
  private final String filePath;
  private final String imageName;

  /**
   * This is the constructor for the command to load an image file.
   * @param filePath String, the file path to the image being uploaded.
   * @throws IllegalArgumentException if the filepath is null.
   */
  public LoadCommand(String filePath, String imageName) throws IllegalArgumentException {
    if (filePath == null || imageName == null) {
      throw new IllegalArgumentException("LoadPPMCommandImpl: File path cannot be null");
    }
    this.filePath = filePath;
    this.imageName = imageName;

  }

  /**
   * This method execute the specific command.
   *
   * @param images ImageDatabase, image model to enforce the command.
   * @throws IllegalArgumentException if image is null.
   */
  @Override
  public void run(ImageDatabase images) throws IllegalArgumentException {
    if (filePath.endsWith(".ppm")) {
      try {
        images.addImage(imageName, new PpmReaderImpl(filePath).read());

      } catch (IOException e) {
        throw new RuntimeException(e);
      }
    } else {
      try {
        images.addImage(imageName, new StandardImageReaderImpl(filePath).read());
      } catch (IOException e) {
        throw new RuntimeException(e);
      }
    }

  }
}
