package view;

import java.awt.*;
import java.awt.image.BufferedImage;

import javax.swing.*;

/**
 * Grace Ou
 * CS5004 Summer2024
 * Final assignment
 * This class creates a drawing panel that extends the JPanel class.
 */
public class DrawingPanel extends JPanel {
  private BufferedImage image;

  /**
   * Constructor for the drawing panel with default white background.
   */
  public DrawingPanel() {
    super();
    setBackground(Color.white);
    setPreferredSize(new Dimension(800, 800));
  }

  /**
   * Drawing the indicated image onto the drawing panel.
   * @param image BufferedImage, image to be projected on panel
   */
  public void drawImage(BufferedImage image) {
    if (image == null) {
      throw new NullPointerException("image is null");
    }
    this.image = image;
    repaint();
  }

  /**
   * Painting a component to the drawing panel.
   * @param g the <code>Graphics</code> object to protect
   */
  @Override
  public void paintComponent(Graphics g) {
    super.paintComponent(g);

    if (this.image != null) {
      g.drawImage(this.image, 0, 0, this);
    }
  }

  public void clearPanel() {
    this.image = null;
    repaint();
  }

}
