package view;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import controller.IViewFeatures;

/**
 * Grace Ou
 * CS5004 Summer2025
 * Final Assignment
 * This class contains the GUI view of a image editor.
 */
public class GUIView extends JFrame implements ActionListener, MouseListener ,ListSelectionListener, ChangeListener {
  private static final Color BUTTON_COLOR = Color.WHITE;
  private static final Color BACKGROUND_COLOR = new Color(221, 221, 221);
  private static final Color BORDER_COLOR = Color.gray;
  private final DrawingPanel drawingPanel;
  private final DefaultListModel<String> listModel;
  private final JList<String> imageList;
  private final ArrayList<IViewFeatures> viewListener;

  /**
   * This is the empty constructor of the GUI view.
   */
  public GUIView() {
    super("Grace's Image Editor");
    initializeFrame();

    this.viewListener = new ArrayList<>();
    this.listModel = new DefaultListModel<>();
    this.drawingPanel = new DrawingPanel();
    this.imageList = new JList<>(listModel);

    //maybe...? Histogram panel
    setUpComponents();
  }

  /**
   * Initializes the Jframe window of the view.
   */
  private void initializeFrame() {
    setSize(1000, 600);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setBackground(BACKGROUND_COLOR);
    setLayout(new BorderLayout());
  }

  /**
   * set up all panels onto the frame.
   */
  private void setUpComponents() {

    // this.add(creatToolBar(), BorderLayout.NORTH);
    this.add(createImageNamePanel(),BorderLayout.WEST);
    this.add(createDisplayPanel(), BorderLayout.CENTER);
    this.add(createCommandPanel(), BorderLayout.EAST);
    this.add(createToolBar(), BorderLayout.NORTH);
  }

  /**
   * Creates a Jpanel containing the tool bar panel containing save and load image.
   * {@return JPanel the tool bar panel containing save and load image.}
   */
  private JPanel createToolBar() {
    JPanel panel = new JPanel();
    panel.setBackground(BACKGROUND_COLOR);
    panel.setPreferredSize(new Dimension(750, 35));
    panel.setBorder(BorderFactory.createLineBorder(Color.black));
    panel.setLayout(new FlowLayout(FlowLayout.LEFT));

    JButton upload = createButton("\uD83D\uDCC1open", "upload");
    JButton download = createButton("\uD83D\uDCBE save", "download");
    JButton delete = createButton("\uD83D\uDDD1 delete", "delete");


    panel.add(upload);
    panel.add(download);
    panel.add(delete);
    return panel;
  }

  /**
   * Creates the display panel that diplays the images.
   * {@return JScrollPane the display panel with scrollbars}
   */
  private JScrollPane createDisplayPanel() {
    drawingPanel.setBackground(Color.WHITE);
    drawingPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
    return new JScrollPane(this.drawingPanel);
  }

  /**
   * Creates the command panel with all the operation commands.
   * @return JPanel the command panel
   */
  private JPanel createCommandPanel() {
    JPanel panel = new JPanel();
    panel.setPreferredSize(new Dimension(250, 100));
    panel.setBackground(BACKGROUND_COLOR);
    panel.setLayout(new FlowLayout(FlowLayout.CENTER));

    panel.add(createGreyscalePanel());
    panel.add(createBrightenPanel());
    panel.add(createDarkenPanel());

    return panel;
  }

  /**
   * Creates a panel with all the greyscale operations.
   * {@return JPanel the panel containing all greyscale operations}
   */
  private JPanel createGreyscalePanel() {
    JPanel greyscalePanel = new JPanel();
    greyscalePanel.setPreferredSize(new Dimension(230, 120));
    greyscalePanel.setBackground(BACKGROUND_COLOR);
    greyscalePanel.setLayout(new GridLayout(3,2,5,5));
    greyscalePanel.setBorder(new CompoundBorder(
            BorderFactory.createTitledBorder("Greyscale Operations"),
            new EmptyBorder(10, 5, 5, 5)));
    JButton luma = createButton("luma", "luma");
    JButton value = createButton("value", "value");
    JButton intensity = createButton("intensity", "intensity");
    JButton red = createButton("red", "red");
    JButton blue = createButton("blue", "blue");
    JButton green = createButton("green", "green");

    greyscalePanel.add(luma);
    greyscalePanel.add(value);
    greyscalePanel.add(intensity);
    greyscalePanel.add(red);
    greyscalePanel.add(blue);
    greyscalePanel.add(green);

    return greyscalePanel;
  }

  /**
   * Creates the brighten panel with scroll bar and apply button.
   * @return JPanel brighten panel with scrollbars and the apply button.
   */
  private JPanel createBrightenPanel() {
    JPanel sliderPanel = new JPanel();
    sliderPanel.setPreferredSize(new Dimension(230, 100));
    sliderPanel.setBorder(BorderFactory.createTitledBorder("Brighten"));
    sliderPanel.setBackground(BACKGROUND_COLOR);
    sliderPanel.setLayout(new FlowLayout(FlowLayout.CENTER));

    JLabel adjustment = new JLabel("adjust by: ");
    adjustment.setPreferredSize(new Dimension(90, 20));
    adjustment.setFont(new Font("Segoe UI", Font.BOLD, 10));
    adjustment.setHorizontalAlignment(JLabel.LEFT);

    JSlider slider = new JSlider(JSlider.HORIZONTAL, 0, 255, 0);
    slider.setPreferredSize(new Dimension(220, 40));
    slider.setFont(new Font("Segoe UI", Font.PLAIN, 8));
    slider.setMajorTickSpacing(50);
    slider.setPaintLabels(true);
    slider.setPaintTicks(true);
    slider.addChangeListener(
            e-> adjustment.setText("adjust by: " + slider.getValue()));

    JButton brightenButton = new JButton("apply");
    brightenButton.addActionListener(e -> {
      String image = imageList.getSelectedValue();
      if (image != null) {
        for (IViewFeatures listener : viewListener) {
          listener.brighten(slider.getValue(), image);
        }
        this.imageList.setSelectedIndex(0);}} );

    sliderPanel.add(slider);
    sliderPanel.add(adjustment);
    sliderPanel.add(brightenButton);

    return sliderPanel;

  }

  /**
   * Creates the darken panel with scroll bar and apply button.
   * @return JPanel darken panel with scrollbars and the apply button.
   */
  private JPanel createDarkenPanel() {
    JPanel sliderPanel = new JPanel();
    sliderPanel.setPreferredSize(new Dimension(230, 100));
    sliderPanel.setBorder(BorderFactory.createTitledBorder("Darken"));
    sliderPanel.setBackground(BACKGROUND_COLOR);
    sliderPanel.setLayout(new FlowLayout(FlowLayout.CENTER));

    JLabel adjustment = new JLabel("adjust by: ");
    adjustment.setPreferredSize(new Dimension(90, 20));
    adjustment.setFont(new Font("Segoe UI", Font.BOLD, 10));
    adjustment.setHorizontalAlignment(JLabel.LEFT);

    JSlider slider = new JSlider(JSlider.HORIZONTAL, 0, 255, 0);
    slider.setPreferredSize(new Dimension(220, 40));
    slider.setFont(new Font("Segoe UI", Font.PLAIN, 8));
    slider.setMajorTickSpacing(50);
    slider.setPaintLabels(true);
    slider.setPaintTicks(true);
    slider.addChangeListener(
            e-> adjustment.setText("adjust by: " + slider.getValue()));

    JButton brightenButton = new JButton("apply");
    brightenButton.addActionListener(e -> {
      String image = imageList.getSelectedValue();
      if (image != null) {
        for (IViewFeatures listener : viewListener) {
          listener.darken(slider.getValue(), image);
        }
        this.imageList.setSelectedIndex(0);}} );

    sliderPanel.add(slider);
    sliderPanel.add(adjustment);
    sliderPanel.add(brightenButton);

    return sliderPanel;
  }

  /**
   * Creates the panel with list of image names.
   * @return JPanel, creates an image name panel.
   */
  private JPanel createImageNamePanel() {
    JPanel panel = new JPanel();
    panel.setPreferredSize(new Dimension(200, 650));
    panel.setBackground(BACKGROUND_COLOR);
    panel.setBorder(BorderFactory.createTitledBorder("Image List"));

    imageList.setBackground(Color.white);
    imageList.setFont(new Font("Arial", Font.PLAIN, 14));
    imageList.setPreferredSize(new Dimension(180, 400));
    imageList.addListSelectionListener(this);
    imageList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    panel.add(imageList);
    return panel;
  }

  /**
   * Adds another image to the image list to be displayed to the view.
   * @param imageID String, the image name to be added to the image list displayed.
   */
  public void addImageId(String imageID){
    listModel.add(0,imageID);
  }

  /**
   * Removes image to the image list to be displayed to the view.
   * @param imageID String, the image name to be added to the image list displayed.
   */
  public void deleteImageId(String imageID){
    listModel.removeElement(imageID);
  }

  /**
   * Clearing the display panel.
   */
  public void clearDisplayPanel(){
    drawingPanel.clearPanel();
  }

  /**
   * Adding a listener to the view.
   * @param viewListener viewListener
   * @throws IllegalArgumentException
   */
  public void addViewListener(IViewFeatures viewListener) throws IllegalArgumentException{
    if (viewListener == null) {
      throw new IllegalArgumentException("viewListener must not be null");
    }
    this.viewListener.add(viewListener);
  }

  /**
   * This method updates the GUI to project a new image.
   * @param image BufferedImage a image to update the to the view.
   */
  public void updateView(BufferedImage image){
    if(image == null){
      throw new IllegalArgumentException("image must not be null");
    }
    drawingPanel.drawImage(image);
  }

  /**
   * Notifies view listeners of commands triggered from the view.
   * @param e the event to be processed
   */
  @Override
  public void actionPerformed(ActionEvent e) {
    //upload command
    if (e.getActionCommand().equals("upload")) {
      JFileChooser chooser = new JFileChooser(".");
      int result = chooser.showOpenDialog(this);
      if (result == JFileChooser.APPROVE_OPTION) {
        File selectedFile = chooser.getSelectedFile();
        String[] name = selectedFile.getName().split("\\.");

        for (IViewFeatures listener : viewListener) {
          try {
            listener.loadImage(selectedFile.getAbsolutePath(), name[0]);
          } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    ex , "file loading error" , JOptionPane.ERROR_MESSAGE);
          }
        }
        this.imageList.setSelectedValue(name[0], true);
      } else if (result == JFileChooser.ERROR_OPTION) {
        JOptionPane.showMessageDialog(this,
                "Cannot open file. Please try again.",
                "File Loading Error", JOptionPane.ERROR_MESSAGE);
      }

      // download command
    } else if (e.getActionCommand().equals("download")) {
      JFileChooser chooser = new JFileChooser(".");
      int result = chooser.showSaveDialog(this);
      if (result == JFileChooser.APPROVE_OPTION) {
        File selectedFile = chooser.getSelectedFile();
        for (IViewFeatures listener : viewListener) {
          try {
            listener.saveImage(selectedFile.getAbsolutePath(), this.imageList.getSelectedValue());
          } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    ex,
                    "Download Error", JOptionPane.ERROR_MESSAGE);
            return;
          }
        }
      } else if (result == JFileChooser.ERROR_OPTION) {
        JOptionPane.showMessageDialog(this,
                "File download failed. Please try again.",
                "File Loading Error", JOptionPane.ERROR_MESSAGE);
      }
    }

    String image = imageList.getSelectedValue();
    if (image != null) {
      for (IViewFeatures listener : viewListener) {
        switch (e.getActionCommand()) {
          case "luma" -> listener.luma(image);
          case "value" -> listener.value(image);
          case "intensity" -> listener.intensity(image);
          case "red" -> listener.redGrey(image);
          case "blue" -> listener.blueGrey(image);
          case "green" -> listener.greenGrey(image);
          case "delete"-> listener.delete(image);
        }
      }
      this.imageList.setSelectedIndex(0);
    }
  }

  /**
   * Called whenever the value of the selection changes.
   *
   * @param e the event that characterizes the change.
   */
  @Override
  public void valueChanged(ListSelectionEvent e) {
    for(IViewFeatures listener : viewListener){
      listener.setCurrentImage(this.imageList.getSelectedValue());
    }
    return;
  }

  /**
   * Invoked when the target of the listener has changed its state.
   *
   * @param e a ChangeEvent object
   */
  @Override
  public void stateChanged(ChangeEvent e) {
  }

  private JButton createButton(String text, String actionCommand){
    JButton button = new JButton(text);
    button.setPreferredSize(new Dimension(75, 25));
    button.setBackground(BUTTON_COLOR);
    button.setOpaque(true);
    button.setForeground(Color.BLACK);
    button.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    button.setBorder(BorderFactory.createLineBorder(Color.BLACK));
    button.setFocusPainted(false);
    button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

    button.addMouseListener(new java.awt.event.MouseAdapter() {
      public void mouseEntered(java.awt.event.MouseEvent evt) {
        button.setBackground(BUTTON_COLOR.darker());
      }
      public void mouseExited(java.awt.event.MouseEvent evt) {
        button.setBackground(BUTTON_COLOR);
      }
    });;

    button.addActionListener(this);
    button.setActionCommand(actionCommand);
    return button;

  }

  /**
   * Invoked when the mouse button has been clicked (pressed
   * and released) on a component.
   *
   * @param e the event to be processed
   */
  @Override
  public void mouseClicked(MouseEvent e) {

  }

  /**
   * Invoked when a mouse button has been pressed on a component.
   *
   * @param e the event to be processed
   */
  @Override
  public void mousePressed(MouseEvent e) {

  }

  /**
   * Invoked when a mouse button has been released on a component.
   *
   * @param e the event to be processed
   */
  @Override
  public void mouseReleased(MouseEvent e) {

  }

  /**
   * Invoked when the mouse enters a component.
   *
   * @param e the event to be processed
   */
  @Override
  public void mouseEntered(MouseEvent e) {

  }

  /**
   * Invoked when the mouse exits a component.
   *
   * @param e the event to be processed
   */
  @Override
  public void mouseExited(MouseEvent e) {

  }
}
