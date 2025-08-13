package model.writers;

import java.io.File;

import javax.imageio.ImageIO;

import model.IImage;

/**
 * Grace Ou
 * CS5004 Assignment 9
 * Assignment 9 IME 2
 * This is the writer class for Standard image files (PNG,JPEG, BMP).
 */
public class StandardImageWriterImpl implements IImageWriter {
  private final String appendable;
  private final String fileType;

  /**
   * This is the constructor for an image writer for standard image files (JPEG, PNG, BMP).
   *
   * @param appendable String, the out-path address for the new written image.
   */
  public StandardImageWriterImpl(String appendable, String fileType) {
    this.appendable = appendable;
    this.fileType = fileType;
  }

  /**
   * This method writes the new image to the indicated filepath.
   *
   * @param image the image taken
   */
  @Override
  public void write(IImage image) throws IllegalArgumentException {
    if (image == null) {
      throw new IllegalArgumentException("Image cannot be null");
    }
    try {
      ImageIO.write(image.getBufferedImage(), fileType, new File(appendable));
    } catch (Exception e) {
      throw new IllegalArgumentException(e);
    }
  }
}
