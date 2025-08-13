package controller.command;

import controller.database.ImageDatabase;
import model.operations.BrightenOperationImpl;
import model.operations.IOperations;


/**
 * Grace Ou
 * CS5004 Summer2025
 * Assignment 9 MIME
 * This is the command for the brighten operation on the model.
 */
public class BrightenCommand implements ICommand {
  private final IOperations operation;
  private final String sourceImageName;
  private final String destinationImageName;

  /**
   * This is the constructor for brighten commands.
   *
   * @param amount               int, amount to brighten image
   * @param sourceImageName      String, name of source model
   * @param destinationImageName String, name of new model.
   */
  public BrightenCommand(int amount, String sourceImageName, String destinationImageName)
          throws IllegalArgumentException {
    if (sourceImageName == null || destinationImageName == null
            || sourceImageName.isEmpty() || destinationImageName.isEmpty()) {
      throw new IllegalArgumentException("sourceImageName and destinationImageName "
              + "cannot be null or empty");
    }
    this.operation = new BrightenOperationImpl(amount);
    this.sourceImageName = sourceImageName;
    this.destinationImageName = destinationImageName;
  }

  /**
   * This method execute the specific command.
   *
   * @param images ImageDatabase, image model to enforce the command.
   * @throws IllegalArgumentException if image is null.
   */
  @Override
  public void run(ImageDatabase images) throws IllegalArgumentException {
    images.addImage(destinationImageName, operation.apply(images.getImage(sourceImageName)));
  }

}
