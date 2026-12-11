import gui.Screen;
import spaceship.SpaceShip;
import sprites.Robot;
import sprites.Device;
import sprites.Wrench;
import javax.swing.JFrame;
import java.awt.image.BufferedImage;
import datastructures.list.LinkedList;
import java.awt.Graphics2D;
import sprites.CardinalDir;
import datastructures.pair.Pair;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;

/**
 * The driver for robot repair game.
 * @author Wendy-Beth Minton
 */
public class Driver
{
  /**
   * Initialize the screen.
   * @param robot the adventurer exploring the world.
   * @param window the window to update.
   * @param ship the ship.
   */
   public static void updateScreen(Robot robot, Device[] devices, Screen window,
       SpaceShip ship, Wrench tool)
   {
     BufferedImage world ;
     Graphics2D g;

     // Get a clean copy of the ship.
     world = ship.getSpaceShipImage();

     // Get the graphics handle.
     g = world.createGraphics();

     // Draw the sprite on top of the world.
     g.drawImage(robot.getSprite(CardinalDir.SOUTH),
       robot.getXCoord() * 32, robot.getYCoord() * 32, null);
     if (tool.wrenchHeld())
     {
       g.drawImage(tool.getSprite(), tool.getXCoord() * 32,
         tool.getYCoord() * 32, null);
     }

     // Draw the Device on top of the world.
     for (int i = 0 ; i < devices.length; i++)
     {
       if (devices[i].getXCoord() != robot.getXCoord() ||
           devices[i].getYCoord() != robot.getYCoord())
             g.drawImage(devices[i].getSprite(),
               devices[i].getXCoord() * 32, devices[i].getYCoord() * 32, null);
     }

     // Draw the wrench on top of the world.
     if (!tool.wrenchHeld())
        g.drawImage(tool.getSprite(), tool.getXCoord() * 32,
          tool.getYCoord() * 32, null);

     // Update the window.
     window.updateDisplay(world);
   }

  /**
   * Animate the path of the robot through the world.
   * @param dirList the list of directions.
   * @param robot the robot exploring the world.
   * @param window the window to update.
   * @param ship the ship.
   */
  public static void animate(LinkedList<Pair<Integer, Integer>> dirList,
      Robot robot, Device[] devices, Screen window, SpaceShip ship, Wrench tool)
  {
    Pair<Integer, Integer> currCell;
    Pair<Integer, Integer> lastCell;
    BufferedImage world ;
    Graphics2D g;
    CardinalDir dir;
    boolean stopAtDev = false;
    boolean stopAtWrench = false;

    // Make sure repair actions are handled correctly. This will allow the bot
    // to back off the device.
    lastCell = dirList.getEntry(dirList.getLength());
    for (int i = 0; i < devices.length; i ++)
    {
      if (lastCell.getFirst() == devices[i].getXCoord() &&
          lastCell.getSecond() == devices[i].getYCoord())
      {
          dirList.insert(dirList.getLength() + 1,
              dirList.getEntry(dirList.getLength() - 1));
         stopAtDev = true;
      }
    }

    // Determine if the robot is going for the wrench.
    if (lastCell.getFirst() == tool.getXCoord() &&
        lastCell.getSecond() == tool.getYCoord())
        stopAtWrench = true;

    for (int i = 1; i <= dirList.getLength(); i++)
    {
      currCell = dirList.getEntry(i);

      // Determine the direction the sprit should face.
      if (currCell.getSecond() > robot.getYCoord())
        dir = CardinalDir.SOUTH;
      else if (currCell.getSecond() < robot.getYCoord())
        dir = CardinalDir.NORTH;
      else if (currCell.getFirst() > robot.getXCoord())
        dir = CardinalDir.EAST;
      else
        dir = CardinalDir.WEST;

      // Update the sprites location.
      robot.setXCoord(currCell.getFirst());
      robot.setYCoord(currCell.getSecond());

      if (tool.wrenchHeld())
      {
        tool.setXCoord(currCell.getFirst());
        tool.setYCoord(currCell.getSecond());
      }

      // Get a clean copy of the ship.
      world = ship.getSpaceShipImage();

      // Get the graphics handle.
      g = world.createGraphics();

      // Draw the sprite on top of the world.
      g.drawImage(robot.getSprite(dir),
        robot.getXCoord() * 32, robot.getYCoord() * 32, null);
      if (tool.wrenchHeld())
        g.drawImage(tool.getSprite(), tool.getXCoord() * 32,
          tool.getYCoord() * 32, null);

      // Draw the Device on top of the world.
      for (int j = 0; j < devices.length; j++)
      {
        if (devices[j].getXCoord() != robot.getXCoord() ||
            devices[j].getYCoord() != robot.getYCoord())
              g.drawImage(devices[j].getSprite(),
                devices[j].getXCoord() * 32, devices[j].getYCoord() * 32, null);
        else if (stopAtDev &&
                devices[j].getXCoord() == robot.getXCoord() &&
                devices[j].getYCoord() == robot.getYCoord() &&
                tool.wrenchHeld())
          devices[j].setRepaired();
      }

      // Draw the wrench on top of the world.
      if (!tool.wrenchHeld() && tool.getXCoord() != robot.getXCoord() ||
          tool.getYCoord() != robot.getYCoord())
         g.drawImage(tool.getSprite(), tool.getXCoord() * 32,
           tool.getYCoord() * 32, null);
      else if (!tool.wrenchHeld() && stopAtWrench &&
              tool.getXCoord() == robot.getXCoord() &&
              tool.getYCoord() == robot.getYCoord())
              tool.setHeld();

      // Update the window.
      window.updateDisplay(world);

      // Pause for a bit.
      pause();
    }
  }

  /**
   * Cause the animation to pause to approximate
   * a rate of 20 FPS.
   */
  public static void pause()
  {
    try
    {
      Thread.sleep(200);
    }
    catch (InterruptedException ex)
    {
      /* Swallow */
    }
  }

  /**
   * Runs the game loop that continues to allow the player to
   * effect the robot until all wiring devices are repaired.
   * @param window the screen to update the graphical view of the game.
   * @param ship the space ship information.
   */
  public static void gameLoop(Screen window, SpaceShip ship)
  {
    Robot robot;
    Device[] devs;
    Wrench tool;
    Pair<Integer, Integer> pt;
    Pair<Integer, Integer> prevLoc = null;
    LinkedList<Pair<Integer, Integer>> path;
    int pathTotal = 0;

    LinkedList<Pair<Integer,Integer>> locs = ship.getRandomLocations(5);
    devs = new Device[3];
    for (int i = 1; i <= 3; i++)
    {
      pt = locs.getEntry(i);
      devs[i - 1] = new Device(pt.getFirst(), pt.getSecond());
    }

    pt = locs.getEntry(4);
    robot = new Robot(pt.getFirst(), pt.getSecond());
    pt = locs.getEntry(5);
    tool = new Wrench(pt.getFirst(), pt.getSecond());

    while (!gameOver(devs))
    {
      Pair<Integer, Integer> loc = window.getNextLocation();
      if (loc == null)
      {
        updateScreen(robot, devs, window, ship, tool);
        pause();
      }
      else if (prevLoc == null || (loc.getSecond() != prevLoc.getSecond() ||
         loc.getFirst() != prevLoc.getFirst()))
      {
        path = ship.getBestPath(robot.getXCoord(), robot.getYCoord(),
            loc.getFirst(), loc.getSecond());
        if (!path.isEmpty())
        {
          pathTotal += path.getLength();
         animate(path, robot, devs, window, ship, tool);
        }
        prevLoc = loc;
       }
       else
       {
         updateScreen(robot, devs, window, ship, tool);
         pause();
       }
    }

  JOptionPane.showMessageDialog(window, "MACK-4-7 was successful (total path length " +
      pathTotal + ")", "Congratulations!",
    JOptionPane.INFORMATION_MESSAGE,
    new ImageIcon(robot.getSprite(CardinalDir.SOUTH)));

  }

  /**
   * Determines if the game is over.
   * @param devs the array of devices to repair.
   * @return true if the game is over; otherwise false.
   */
  public static boolean gameOver(Device[] devs)
  {
    for (int i = 0; i < devs.length; i++)
      if (!devs[i].wasRepaired())
        return false;

    return true;
  }

  public static void main(String[] args)
  {
    SpaceShip ship;
    Screen window;
    boolean done = false;

    ship = new SpaceShip("maps/map.txt");
    window = new Screen(ship.getWidth() * 32, ship.getHeight() * 32);
    window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    window.setVisible(true);

    // Keep creating new instances until the user is done with the game.
    while (!done)
    {
      gameLoop(window, ship);

      if (JOptionPane.showConfirmDialog(window, "Do you want to play again?",
          "Continue", JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION)
            done = true;
    }

    // We're done, clean up.
    window.dispose();
  }
}
