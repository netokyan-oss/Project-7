package spaceship;

import datastructures.dictionary.LinkedDictionary;
import datastructures.graph.DirectedGraph;
import datastructures.list.LinkedList;
import java.awt.image.BufferedImage;
import java.awt.Graphics2D;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import javax.imageio.ImageIO;
import java.io.IOException;
import datastructures.pair.Pair;
import java.util.Random;

/**
 * Represents a given space ship.
 * @author Wendy-Beth Minton
 */
public class SpaceShip
{
  private DirectedGraph<String> map; // The map of the space ship.
  private LinkedDictionary<String, Tile> tiles;    // The data about the tiles of the map.
  private LinkedDictionary<String, BufferedImage> textures;
  private int width;  // The width of the map (in cells).
  private int height; // The height of the map (in cells).
  private final int tileHeight = 32;
  private final int tileWidth = 32;

  /**
   * Loads a new space ship from the map file.
   * @param mapName the name of the file containing the map
   */
  public SpaceShip(String mapName)
  {
    map = new DirectedGraph<String>();
    tiles = new LinkedDictionary<String, Tile>();

    // Generate a random space ship with the correct number of rooms.
    loadMap(mapName);

    // load the textures.
    loadTextures();
  }

  /**
   * Get the best path from the current location to the destination.
   * @param startX the starting x location.
   * @param startY the starting y location.
   * @param endX the ending x location.
   * @param endY the ending y location.
   * @return a LinkedList of x-y tile coordinates.
   */
  public LinkedList<Pair<Integer, Integer>> getBestPath(int startX, int startY, int endX,
                                        int endY)
  {
    String start = getCellName(startX, startY);
    String end = getCellName(endX, endY);
    LinkedList<String> labels = map.getBestPath(start, end,
        new EuclideanHeuristic(tiles));
    LinkedList<Pair<Integer, Integer>> path = new LinkedList<>();

    for (int i = 1; i <= labels.getLength(); i++)
    {
      Tile tile = tiles.getValue(labels.getEntry(i));
      path.insert(path.getLength() + 1,
          new Pair<Integer, Integer>(tile.getXCoord(), tile.getYCoord()));
    }
    return path;
  }

  /**
   * Gets the width of the map in cells.
   * @return a positive integer representing the width.
   */
  public int getWidth()
  {
    return width;
  }

  /**
   * Gets the height of the map in cells.
   * @return a positive integer representing the height.
   */
  public int getHeight()
  {
    return height;
  }

  /**
   * Gets an image representing the space ship built using
   * the textures from the texture map.
   * @return an image version of the space ship.
   * @throws IllegalArgumentException if the textures are
   * not the same size.
   */
  public BufferedImage getSpaceShipImage() throws IllegalArgumentException
  {
    BufferedImage rv;
    Graphics2D g;

    rv = new BufferedImage(tileWidth * width, tileHeight * height,
       BufferedImage.TYPE_INT_ARGB);

    g = rv.createGraphics();

    // Place all of the tiles on the image.
    for (int y = 0; y < height; y++)
      for (int x = 0; x < width; x++)
      {
        g.drawImage(textures.getValue(
               tiles.getValue(getCellName(x, y)).getTextureName()),
               x * tileWidth, y * tileHeight, null);
      }
    return rv;
  }

  /**
   * Gets a random location in the space ship.
   * @return a pair representing the (x,y) coordinate of
   * of the tile.
   */
  public Pair<Integer, Integer> getRandomLocation()
  {
    Random rand = new Random();
    int x;
    int y;

    do {
      x = rand.nextInt(width);
      y = rand.nextInt(height);
    } while (!tiles.getValue(getCellName(x, y)).getTextureName().equals("platform"));

    return new Pair<Integer, Integer> (x, y);
  }

  /**
   * Gets {@code n} random locations in the space ship.
   * @param n the number of unique random locations.
   * @return a list of pairs representing (x,y)
   */
  public LinkedList<Pair<Integer, Integer>> getRandomLocations(int n)
  {
    LinkedList<Pair<Integer, Integer>> locs = new LinkedList<>();
    Pair<Integer, Integer> location;

    for (int i = 0; i < n; i++)
    {
      do
      {
        location = getRandomLocation();
      } while (locs.contains(location));
      locs.insert(locs.getLength() + 1, location);
    }
    return locs;
  }

  /*******************
   *
   * Private Methods
   *
   *******************/

  /**
   * Make a cell name from the location.
   * @param row the row number.
   * @param col the column number.
   * @return a string of the form (row, col).
   */
  private String getCellName(int x, int y)
  {
    return "(" + x + ", " + y + ")";
  }

  /**
   * Loads the map and uses it to build the appropriate graph.
   * @param mapName the name of the file containing the map.
   */
  private void loadMap(String mapName)
  {
    Scanner input = null;
    try
    {
      input = new Scanner(new File(mapName));
      width = Integer.parseInt(input.nextLine().trim());
      height = Integer.parseInt(input.nextLine().trim());

      String[][] codes = new String[height][width];
      for (int y = 0; y < height; y++)
      {
        String[] row = input.nextLine().trim().split("\\s+");
        for (int x = 0; x < width; x++)
        {
          String code = row[x];
          codes[y][x] = code;
          String name = getCellName(x, y);
          tiles.add(name, new Tile(name, x, y, decode(code)));

          if (!code.equals("#") && !code.equals("^") &&
              !code.equals("@") && !code.equals("!"))
            map.addVertex(name);
        }
      }

      // Connect each floor tile to its adjacent floor tiles.
      for (int y = 0; y < height; y++)
      {
        for (int x = 0; x < width; x++)
        {
          String here = getCellName(x, y);
          if (!mapHasVertex(here))
            continue;

          if (x + 1 < width)
          {
            String right = getCellName(x + 1, y);
            if (mapHasVertex(right))
            {
              map.addEdge(here, right);
              map.addEdge(right, here);
            }
          }
          if (y + 1 < height)
          {
            String below = getCellName(x, y + 1);
            if (mapHasVertex(below))
            {
              map.addEdge(here, below);
              map.addEdge(below, here);
            }
          }
        }
      }
    }
    catch (FileNotFoundException ex)
    {
      ex.printStackTrace();
    }
    finally
    {
      if (input != null)
        input.close();
    }
  }

  /**
   * Checks whether a location is a walkable vertex in the map.
   * @param name the coordinate label.
   * @return true when the location can be entered.
   */
  private boolean mapHasVertex(String name)
  {
    Tile tile = tiles.getValue(name);
    return tile != null && tile.getTextureName().equals("platform");
  }

  /**
   * Load the image map and build the tile texture dictionary.
   * We will assume that we will only work with 16 x 16 pixel
   * textures.
   */
  private void loadTextures()
  {
    BufferedImage textureMap;
    textures  = new LinkedDictionary<>();

    try
    {
      textureMap = ImageIO.read(new File("assets/scifi.png"));
      textures.add("wall", textureMap.getSubimage(128, 0, tileWidth, tileHeight));
      textures.add("platform", textureMap.getSubimage(448, 256, tileWidth, tileHeight));
      textures.add("terminal", textureMap.getSubimage(320,128, tileWidth, tileHeight));
      textures.add("computer", textureMap.getSubimage(352, 64, tileWidth, tileHeight));
      textures.add("space", textureMap.getSubimage(288, 480, tileWidth, tileHeight));
    }
    catch (IOException ex)
    {
      ex.printStackTrace();
    }
  }

  private String decode(String code)
  {
    if (code.equals("#"))
      return "wall";
    if (code.equals("@"))
      return "terminal";
    if (code.equals("."))
      return "platform";
    if (code.equals("^"))
      return "computer";
    if (code.equals("!"))
      return "space";
    return null;
  }
}
