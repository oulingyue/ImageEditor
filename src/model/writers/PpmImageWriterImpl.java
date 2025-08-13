package model.writers;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import model.IImage;
import model.Pixel;

/**
 * Grace Ou
 * CS5004 Summer2025
 * Assignment 8 IME
 * This is the view.PpmWriterImpl class that writes the new view of an image in a PPM format.
 */
public class PpmImageWriterImpl implements IImageWriter {
  private final Appendable appendable;

  /**
   * This constructor takes in an appendable to append the new image.
   *
   * @param appendable Appendable, the destination to transmit the new view.
   */
  public PpmImageWriterImpl(Appendable appendable) throws IllegalArgumentException {
    if (appendable == null) {
      throw new IllegalArgumentException("Appendable may not be null");
    }
    this.appendable = appendable;
  }

  /**
   * This is the second constructor for ppm writer that only takes in the filepath as a string.
   * @param filePath String file path to write the image
   * @throws IllegalArgumentException if the FileWriter fails.
   */
  public PpmImageWriterImpl(String filePath) throws IllegalArgumentException {
    try {
      this.appendable = new FileWriter(filePath);
    } catch (IOException e) {
      throw new IllegalArgumentException(e);
    }
  }

  /**
   * This method transmits the given image model to the current appendable.
   *
   * @param image the new image model.
   */
  @Override
  public void write(IImage image) throws IllegalArgumentException {
    if (image == null) {
      throw new IllegalArgumentException("Image may not be null");
    }

    List<String> result = this.buildFileStarter(image);
    result.add(buildImage(image));
    try {
      this.appendable.append(String.join("\n", result));
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

  /**
   * A helper method that builds a new PPM file
   * via a list of strings.
   * {@return a list of strings that can be written to a ppm file}
   */
  private List<String> buildFileStarter(IImage image) {
    // Create return ArrayList
    List<String> finalRes = new ArrayList<>();
    // Add the ppm file expected header
    finalRes.add("P3");
    finalRes.add(image.getWidth() + " " + image.getHeight());
    finalRes.add(String.valueOf(255));
    return finalRes;
  }

  /**
   * A helper method that builds a new PPM file via a list of strings.
   * {@return a list of strings that can be written to a ppm file}
   */
  private String buildImage(IImage image) {
    List<String> finalRes = new ArrayList<>();
    int x = image.getWidth() - 1;
    for (Pixel p : image.getImage()) {
      if (p.getX() < x) {
        finalRes.add(p + " ");
      } else {
        finalRes.add(p + "\n");
      }
    }
    return String.join("", finalRes);
  }

}
