package spaceship;

import datastructures.dictionary.LinkedDictionary;
import datastructures.graph.HeuristicInterface;

/**
 * Calculates straight-line distance between two map locations.
 */
public class EuclideanHeuristic implements HeuristicInterface<String>
{
  private LinkedDictionary<String, Tile> tiles;

  /**
   * Creates a heuristic using the map's tile dictionary.
   * @param tiles dictionary of tile labels and tile information.
   */
  public EuclideanHeuristic(LinkedDictionary<String, Tile> tiles)
  {
    this.tiles = tiles;
  }

  /**
   * Returns Euclidean distance between two tile locations.
   * @param start starting tile label.
   * @param end destination tile label.
   * @return straight-line distance, or zero if a tile is missing.
   */
  public double getDistance(String start, String end)
  {
    Tile first = tiles.getValue(start);
    Tile second = tiles.getValue(end);
    if (first == null || second == null)
      return 0.0;

    double dx = second.getXCoord() - first.getXCoord();
    double dy = second.getYCoord() - first.getYCoord();
    return Math.sqrt(dx * dx + dy * dy);
  }
}
