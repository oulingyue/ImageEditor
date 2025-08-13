package controller.command;

import controller.database.ImageDatabase;
import model.operations.GreenGreyScaleImpl;

/**
 * Grace Ou
 * CS5004 Summer2025
 * Assignment 9 MIME
 * This is the command for the green grey-scale operation on the model.
 */
public class GreenGreyScaleCommand extends AbstractGreyScaleCommand {
  /**
   * This is the constructor for all greyscale commands.
   *
   * @param source      String, name of the source model
   * @param destination String, name of the new model after the command
   */
  public GreenGreyScaleCommand(String source, String destination) {
    super(source, destination);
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
    images.addImage(destination, new GreenGreyScaleImpl().apply(images.getImage(source)));
  }
}
