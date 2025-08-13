package model.readers;

import java.io.IOException;

import model.IImage;

/**
 * Grace Ou
 * CS5004 Summer2025
 * Assignment 8 IME
 * This is the IViewReader interface for file readers.
 */
public interface IImageReader {
  /**
   * This method takes the path and reads the image based on the file path.
   */
  IImage read() throws IOException;
}
