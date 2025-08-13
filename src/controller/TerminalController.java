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
import controller.database.ImageDatabase;

/**
 * Grace Ou
 * Assignment 9 MIME
 * This is the IMEController class that stores the command patterns and run function to start the
 * controller.
 */
public class TerminalController implements IController{

  private final Map<String, Function<Scanner, ICommand>> genericCommands;
  private final ImageDatabase images;
  private final Scanner scanner;

  /**
   * This is the constructor for the IME Controller. The constructor only takes in a
   * readable object, which it will read from to take instructions.
   *
   * @param readable the readable script that the controller reads from
   */
  public TerminalController(Readable readable) {
    this.scanner = new Scanner(readable);
    this.genericCommands = new HashMap<>();
    this.images = new ImageDatabase();
    initializeKnownCommands();
  }

  /**
   * This is the private initializer for all the commands that the controller expects to take in.
   */
  private void initializeKnownCommands() {
    genericCommands.put("load", (Scanner s) -> {
      String filePath = s.next();
      String imageName = s.next();
      return new LoadCommand(filePath, imageName);
    });
    genericCommands.put("save", (Scanner s) -> {
      String outPath = s.next();
      String imageName = s.next();
      return new SaveCommand(outPath, imageName);
    });
    genericCommands.put("brighten", (Scanner s) -> {
      int amount = s.nextInt();
      String source = s.next();
      String destination = s.next();
      return new BrightenCommand(amount, source, destination);
    });

    genericCommands.put("darken", (Scanner s) -> {
      int amount = s.nextInt();
      String source = s.next();
      String destination = s.next();
      return new DarkenCommand(amount, source, destination);
    });

    genericCommands.put("value-component", (Scanner s) -> {
      String source = s.next();
      String destination = s.next();
      return new ValueCommand(source, destination);
    });

    genericCommands.put("luma-component", (Scanner s) -> {
      String source = s.next();
      String destination = s.next();
      return new LumaCommand(source, destination);
    });

    genericCommands.put("intensity-component", (Scanner s) -> {
      String source = s.next();
      String destination = s.next();
      return new IntensityCommand(source, destination);
    });
    genericCommands.put("red-component", (Scanner s) -> {
      String source = s.next();
      String destination = s.next();
      return new RedGreyScaleCommand(source, destination);
    });
    genericCommands.put("blue-component", (Scanner s) -> {
      String source = s.next();
      String destination = s.next();
      return new BlueGreyScaleCommand(source, destination);
    });
    genericCommands.put("green-component", (Scanner s) -> {
      String source = s.next();
      String destination = s.next();
      return new GreenGreyScaleCommand(source, destination);
    });
  }

  /**
   * The run method of the controller. This method takes in arguments and process them based on the
   * command pattern built into this class.
   */
  public void run() {
    while (scanner.hasNext()) {
      String in = scanner.next();
      if (in.equalsIgnoreCase("q") || in.equalsIgnoreCase("quit")) {
        return;
      }
      Function<Scanner, ICommand> cmd = genericCommands.get(in);
      if (cmd == null) {
        System.err.println("Unknown command: " + in + ". try again.");
        continue;
      }
      try {
        ICommand c = cmd.apply(scanner);
        c.run(images);
        System.out.println("Command executed successfully.");
      } catch (Exception e) {
        System.err.println("could not understand command" + e);

      }
    }
  }
}
