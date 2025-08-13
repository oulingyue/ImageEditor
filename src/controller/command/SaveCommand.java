package controller.command;

import controller.database.ImageDatabase;
import model.IImage;
import model.writers.PpmImageWriterImpl;
import model.writers.StandardImageWriterImpl;

/**
 * Grace Ou
 * CS5004 Summer2025
 * Assignment 9 MIME
 * This is the command for saving an image file based on a model.
 */
public class SaveCommand implements ICommand {
  private final String path;
  private final String source;

  /**
   * This is the constructor for the save command. it takes in the destination filepath, as well
   * as the name and file type we are trying to save to.
   *
   * @param filePath String, file path to saving location.
   * @throws IllegalArgumentException if the file path is null.
   */
  public SaveCommand(String filePath, String source) throws IllegalArgumentException {
    if (filePath == null) {
      throw new IllegalArgumentException("File path cannot be null.");
    }
    this.path = filePath;
    this.source = source;
  }

  /**
   * This method execute the specific command.
   *
   * @param images ImageDatabase, image model to enforce the command
   *               {@return the current image to be written.}
   */
  @Override
  public void run(ImageDatabase images) throws IllegalArgumentException {
    if (images == null) {
      throw new IllegalArgumentException("Image can't be null");
    }
    IImage sourceImage = images.getImage(this.source);
    if (path.endsWith("ppm")) {
      new PpmImageWriterImpl(this.path).write(sourceImage);
    } else if (path.endsWith("png")) {
      new StandardImageWriterImpl(this.path, "png").write(sourceImage);
    } else if (path.endsWith("jpg")) {
      new StandardImageWriterImpl(this.path, "jpg").write(sourceImage);
    } else if (path.endsWith("BMP")) {
      new StandardImageWriterImpl(this.path, "BMP").write(sourceImage);
    } else {
      throw new IllegalArgumentException("Unsupported image format.");
    }
  }
}

