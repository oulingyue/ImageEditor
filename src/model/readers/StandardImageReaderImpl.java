package model.readers;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import model.IImage;
import model.ImageImpl;

/**
 * Grace Ou
 * Assignment 9 IME 2
 * This is the reader class for Standard image files (PNG,JPEG, BMP).
 */
public class StandardImageReaderImpl implements IImageReader {
  private final String reader;

  /**
   * This constructor takes in a Readable that is either a fileReader OR a
   * String reader and processes it. Enabling stringReader will make it easier
   * for testing purposes.
   *
   * @param reader Readable, what the model would take in.
   */
  public StandardImageReaderImpl(String reader) throws IllegalArgumentException {
    if (reader == null) {
      throw new IllegalArgumentException("reader cannot be null");
    }
    this.reader = reader;
  }

  /**
   * This method takes the path and reads the image based on the file path.
   */
  @Override
  public IImage read() throws IOException {

    BufferedImage image = ImageIO.read(new File(this.reader));

    IImage model = new ImageImpl();

    for (int i = 0; i < image.getHeight(); i++) {
      for (int j = 0; j < image.getWidth(); j++) {
        Color c = new Color(image.getRGB(j, i));
        int r = c.getRed();
        int g = c.getGreen();
        int b = c.getBlue();

        model.setPixel(j, i, r, g, b);
      }
    }
    return model;
  }
}
