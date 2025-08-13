package model.readers;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

import model.IImage;
import model.ImageImpl;

/**
 * Grace Ou
 * CS5004 Summer2025
 * Assignment 8 IME
 * This is the PpmReader class that takes in a ppm file and reads it.
 */
public class PpmReaderImpl implements IImageReader {
  private final Readable reader;

  /**
   * This constructor takes in a Readable that is either a fileReader OR a
   * String reader and processes it. Enabling stringReader will make it easier
   * for testing purposes.
   *
   * @param reader Readable, what the model would take in.
   */
  public PpmReaderImpl(Readable reader) throws IllegalArgumentException {
    if (reader == null) {
      throw new IllegalArgumentException("reader cannot be null");
    }
    this.reader = reader;
  }

  /**
   * This constructor takes in a Readable that is either a fileReader OR a
   * String reader and processes it. Enabling stringReader will make it easier
   * for testing purposes.
   *
   * @param inPath String, what the model would take in.
   */
  public PpmReaderImpl(String inPath) throws IllegalArgumentException, FileNotFoundException {
    if (inPath == null) {
      throw new IllegalArgumentException("inpath cannot be null");
    }
    this.reader = new FileReader(inPath);
  }

  /**
   * This method takes the path and reads the image based on the file path.
   *
   * @throws IOException if the file enter does not match the PPM format.
   */
  @Override
  public IImage read() throws IOException {
    Scanner sc;

    sc = new Scanner(this.reader);
    StringBuilder builder = new StringBuilder();
    //read the file line by line, and populate a string. This will throw away any comment lines
    while (sc.hasNextLine()) {
      String s = sc.nextLine();
      if (s.charAt(0) != '#') {
        builder.append(s).append(System.lineSeparator());
      }
    }

    //now set up the scanner to read from the string we just built
    sc = new Scanner(builder.toString());

    String token;

    token = sc.next();
    if (!token.equals("P3")) {
      throw new IOException("Unsupported ppm file. file should start with 'P3'");
    }
    int width = sc.nextInt();
    int height = sc.nextInt();
    int maxValue = sc.nextInt();

    IImage image = new ImageImpl();

    for (int i = 0; i < height; i++) {
      for (int j = 0; j < width; j++) {
        int r = sc.nextInt();
        int g = sc.nextInt();
        int b = sc.nextInt();
        image.setPixel(j, i, r, g, b);
        // System.out.println("Color of pixel ("+j+","+i+"): "+ r+","+g+","+b);
      }
    }
    return image;
  }

}
