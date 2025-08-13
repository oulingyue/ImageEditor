package controller.command;

import controller.database.ImageDatabase;
import model.operations.BlueGreyScaleImpl;

/**
 * Grace Ou
 * CS5004 Summer2025
 * Assignment 9 IME 2
 * This is the command to apply blue-grey scale to an image.
 */
public class BlueGreyScaleCommand extends AbstractGreyScaleCommand {
  /**
   * This is the constructor for the blue-greyscale commands.
   *
   * @param source      String, name of the source model
   * @param destination String, name of the new model after the command
   */
  public BlueGreyScaleCommand(String source, String destination) {
    super(source, destination);
  }

  /**
   * This method execute the specific command.
   *
   * @param images IImageDatabase, image model to enforce the command.
   *               {@return image after the command has been run.}
   * @throws IllegalArgumentException if image is null.
   */
  @Override
  public void run(ImageDatabase images) throws IllegalArgumentException {
    images.addImage(destination, new BlueGreyScaleImpl().apply(images.getImage(source)));
  }
}
