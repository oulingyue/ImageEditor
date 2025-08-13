package controller.command;

import controller.database.ImageDatabase;

/**
 * Grace Ou
 * CS5004 Summer 2025
 * Final Assignment
 * This is the delete image command for the photo editor.
 */
public class deleteCommand implements ICommand {
  private final String imageName;

  public deleteCommand(String imageName) {
    this.imageName = imageName;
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
    images.deleteImage(this.imageName);

  }
}
