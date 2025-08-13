package controller.command;
import controller.database.ImageDatabase;
import model.operations.DarkenOperationImpl;
import model.operations.IOperations;

/**
 * Grace Ou
 * CS5004 Summer2025
 * Assignment 9 MIME
 * This is the command for the darken operation on the model.
 */
public class DarkenCommand implements ICommand {
  private final IOperations operations;
  private final String source;
  private final String destination;

  /**
   * This is the constructor for the darken command.
   *
   * @param amount      int amount to darken image
   * @param source      String, name of source image
   * @param destination String, name of new image
   */
  public DarkenCommand(int amount, String source, String destination) {
    if (source == null || destination == null
            || source.isEmpty() || destination.isEmpty()) {
      throw new IllegalArgumentException("sourceImageName and destinationImageName "
              + "cannot be null or empty");
    }
    this.operations = new DarkenOperationImpl(amount);
    this.source = source;
    this.destination = destination;
  }

  /**
   * This method execute the specific command.
   *
   * @param images ImageDatabase, image model to enforce the command.
   * @throws IllegalArgumentException if image is null.
   */
  @Override
  public void run(ImageDatabase images) throws IllegalArgumentException {
    images.addImage(destination, this.operations
                    .apply(images.getImage(source)));
  }
}
