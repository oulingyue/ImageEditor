package controller;

import view.GUIView;


/**
 * Grace Ou
 * CS5004 Summer2025
 * Final Assignment
 * This is the main class that runs the photo editor GUI.
 */
public class Main {

  /**
   * Connecting the view with the controller and running the GUI.
   * @param args String[] arguments passed in.
   */
  public static void main(String[] args) {
    GUIView view = new GUIView();
    IController controller = new GUIController(view);
    controller.run();
  }
}