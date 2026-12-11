package datastructures.graph;

/**
 * A heuristic interface for A* search that allows for the computation
 * of the optimistic distance.
 * @author Wendy-Beth Minton
 */
public interface HeuristicInterface<T>
{
  /**
   * Gets the optimal distance between the vertex with identifier
   * {@code start} and {@code end}.
   * @param start the start vertex label. 
   * @param end the end vertex label.
   * @return a distance as a positive number.
   */
  public double getDistance(T start, T end);
}
