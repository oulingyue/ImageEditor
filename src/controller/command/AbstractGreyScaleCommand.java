package controller.command;

import controller.database.ImageDatabase;

/**
 * Grace Ou
 * CS5004 Summer2025
 * Assignment 9 IME 2
 * This is the abstract class for grey scale commands.
 */
public abstract class AbstractGreyScaleCommand implements ICommand {
  protected final String destination;
  protected final String source;

  /**
   * This is the constructor for all greyscale commands.
   *
   * @param sourceName      String, name of the source model
   * @param destinationName String, name of the new model after the command
   */
  public AbstractGreyScaleCommand(String sourceName, String destinationName)
          throws IllegalArgumentException {
    if (sourceName == null || destinationName == null
            || sourceName.isEmpty() || destinationName.isEmpty()) {
      throw new IllegalArgumentException("sourceImageName and destinationImageName "
              + "cannot be null or empty");
    }
    this.destination = destinationName;
    this.source = sourceName;

  }

  /**
   * This method execute the specific command.
   *
   * @param images ImageDatabase, image model to enforce the command.
   *               {@return image after the command has been run.}
   * @throws IllegalArgumentException if image is null.
   */
  @Override
  public void run(ImageDatabase images) throws IllegalArgumentException {
    return;
  }
}
