package controller;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Function;

import controller.command.BlueGreyScaleCommand;
import controller.command.BrightenCommand;
import controller.command.DarkenCommand;
import controller.command.GreenGreyScaleCommand;
import controller.command.ICommand;
import controller.command.IntensityCommand;
import controller.command.LoadCommand;
import controller.command.LumaCommand;
import controller.command.RedGreyScaleCommand;
import controller.command.SaveCommand;
import controller.command.ValueCommand;
import controller.command.deleteCommand;
import controller.database.ImageDatabase;
import view.GUIView;

/**
 * Grace Ou
 * Assignment 9 MIME
 * This is the IMEController class that stores the command patterns and run function to start the
 * controller.
 */
public class GUIController implements IController, IViewFeatures {
  private final Map<String, Function<Scanner, ICommand>> genericCommands;
  private final ImageDatabase images;
  private final GUIView view;

  /**
   * Constructor for controller of a photo-editor.
   * @param view GUIView a view of the photo-editor.
   */
  public GUIController(GUIView view) {
    this.genericCommands = new HashMap<>();
    this.images = new ImageDatabase();
    this.view = view;
    view.addViewListener(this);
  }

  /**
   * The run method of the controller. This method takes in arguments and process them based on the
   * command pattern built into this class.
   */
  public void run() {
    view.setVisible(true);
  }

  /**
   * Sets the current view display based on image input into this function.
   * @param path String, image name
   */
  @Override
  public void setCurrentImage(String path) {
    if (path == null) {
      return;
    }
    view.updateView(images.getImage(path).getBufferedImage());
  }

  /**
   * This method allows controller to load image in the view.
   * @param path String, in path of the image being loaded.
   */
  @Override
  public void loadImage(String path, String imageName) throws IllegalArgumentException {
    try {
      new LoadCommand(path, imageName).run(images);
    } catch (Exception e) {
      throw new IllegalArgumentException(e);
    }
    view.updateView(images.getImage(imageName).getBufferedImage());
    view.addImageId(imageName);
  }

  /**
   * This method initiates the save command to save a image to the indicated path.
   * @param outPath String, outpath to save image
   * @param imageId String, image name
   * @throws IllegalArgumentException if the save commadn fails.
   */
  @Override
  public void saveImage(String outPath, String imageId) throws IllegalArgumentException {
    try {
      new SaveCommand(outPath, imageId).run(images);
    } catch (IllegalArgumentException e) {
      throw new IllegalArgumentException(e);
    }
  }

  /**
   * This method applies luma greyscale to an image.
   * @param imageName String, name of image
   */
  @Override
  public void luma(String imageName) {
    String newName = imageName + "-luma";
    if (!images.hasImage(newName)) {
      new LumaCommand(imageName,newName).run(images);
      view.updateView(images.getImage(newName).getBufferedImage());
      view.addImageId(newName);
    }

  }

  /**
   * This method applies the Value greyScale command to an image and projects it onto the view.
   * @param imageName String, name of image
   */
  @Override
  public void value(String imageName) {
    String newName = imageName + "-value";
    if (!images.hasImage(newName)) {
      new ValueCommand(imageName,newName).run(images);
      view.updateView(images.getImage(newName).getBufferedImage());
      view.addImageId(newName);
    }

  }

  /**
   * This method applies the intensity greyScale command to an image and projects it onto the view.
   * @param imageName String, name of image
   */
  @Override
  public void intensity(String imageName) {
    String newName = imageName + "-intensity";
    if (!images.hasImage(newName)) {
      new IntensityCommand(imageName,newName).run(images);
      view.updateView(images.getImage(newName).getBufferedImage());
      view.addImageId(newName);
    }

  }

  /**
   * This method applies the red-component greyScale command to an image and
   * projects it onto the view.
   * @param imageName String, name of image
   */
  @Override
  public void redGrey(String imageName) {
    String newName = imageName + "-red";
    if (!images.hasImage(newName)) {
      new RedGreyScaleCommand(imageName,newName).run(images);
      view.updateView(images.getImage(newName).getBufferedImage());
      view.addImageId(newName);
    }
  }

  /**
   * This method applies the blue-component greyScale command to an image and
   * projects it onto the view.
   * @param imageName String, name of image
   */
  @Override
  public void blueGrey(String imageName) {
    String newName = imageName + "-blue";
    if (!images.hasImage(newName)) {
      new BlueGreyScaleCommand(imageName,newName).run(images);
      view.updateView(images.getImage(newName).getBufferedImage());
      view.addImageId(newName);
    }

  }

  /**
   * This method applies the green-component greyScale command to an image and
   * projects it onto the view.
   * @param imageName String, name of image
   */
  @Override
  public void greenGrey(String imageName) {
    String newName = imageName + "-green";
    if (!images.hasImage(newName)) {
      new GreenGreyScaleCommand(imageName,newName).run(images);
      view.updateView(images.getImage(newName).getBufferedImage());
      view.addImageId(newName);
    }

  }

  /**
   * This method applies the brighten command to an image and
   * projects it onto the view.
   * @param amount int, amount to brighten image
   * @param imageName String, name of image
   */
  @Override
  public void brighten(int amount, String imageName) {
    String newName = imageName + "-b" + amount;
    if (!images.hasImage(newName)) {
      new BrightenCommand(amount, imageName, newName).run(images);
      view.updateView(images.getImage(newName).getBufferedImage());
      view.addImageId(newName);
    }
  }

/**
 * This method applies the darken command to an image and
 * projects it onto the view.
 * @param amount int, amount to brighten image
 * @param imageName String, name of image
 */
  @Override
  public void darken(int amount, String imageName) {
      String newName = imageName + "-d" + amount;
      if (!images.hasImage(newName)) {
        new DarkenCommand(amount,imageName,newName).run(images);
        view.updateView(images.getImage(newName).getBufferedImage());
        view.addImageId(newName);
    }

  }

  /**
   * This method deletes an image from the list of loaded images.
   *
   * @param imageId String name of the image
   */
  @Override
  public void delete(String imageId) {
    new deleteCommand(imageId).run(images);
    view.deleteImageId(imageId);
    view.clearDisplayPanel();

  }

}
