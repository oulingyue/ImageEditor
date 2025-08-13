package controller.command;

import controller.database.ImageDatabase;

/**
 * Grace Ou
 * Assignment 9 IME 2
 * This is the command interface for all operations on images.
 */
public interface ICommand {
  /**
   * This method execute the specific command.
   *
   * @param images ImageDatabase, image model to enforce the command.
   *               {@return image after the command has been run.}
   * @throws IllegalArgumentException if image is null.
   */
  void run(ImageDatabase images) throws IllegalArgumentException;
}
