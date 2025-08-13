package controller;

/**
 * Grace Ou
 * CS5004 Summer2025
 * Final assignment
 * IViewFeatures interface that covers all actions from the view that the controller should handle.
 */
public interface IViewFeatures {

  /**
   * Sets the current view display based on image input into this function.
   * @param path String, image name
   */
  void setCurrentImage(String path);

  /**
   * This method allows controller to load image in the view.
   * @param path String, in path of the image being loaded.
   */
  void loadImage(String path, String imageId) throws Exception;

  /**
   * This method initiates the save command to save a image to the indicated path.
   * @param outPath String, outpath to save image
   * @param imageId String, image name
   * @throws IllegalArgumentException if the save commadn fails.
   */
  void saveImage(String outPath, String imageId) throws Exception;

  /**
   * This method applies luma greyscale to an image.
   * @param imageName String, name of image
   */
  void luma(String imageName);

  /**
   * This method applies the Value greyScale command to an image and projects it onto the view.
   * @param imageName String, name of image
   */
  void value(String imageName);

  /**
   * This method applies the intensity greyScale command to an image and projects it onto the view.
   * @param imageName String, name of image
   */
  void intensity(String imageName);

  /**
   * This method applies the red-component greyScale command to an image and
   * projects it onto the view.
   * @param imageName String, name of image
   */
  void redGrey(String imageName);

  /**
   * This method applies the blue-component greyScale command to an image and
   * projects it onto the view.
   * @param imageName String, name of image
   */
  void blueGrey(String imageName);

  /**
   * This method applies the green-component greyScale command to an image and
   * projects it onto the view.
   * @param imageName String, name of image
   */
  void greenGrey(String imageName);

  /**
   * This method applies the brighten command to an image and
   * projects it onto the view.
   * @param amount int, amount to brighten image
   * @param imageId String, name of image
   */
  void brighten(int amount, String imageId);


  /**
   * This method applies the darken command to an image and
   * projects it onto the view.
   * @param amount int, amount to brighten image
   * @param imageId String, name of image
   */
  void darken(int amount, String imageId);

  /**
   * This method deletes an image from the list of loaded images.
   * @param imageId String name of the image
   */
  void delete(String imageId);
}
