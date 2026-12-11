package datastructures.graph;

import datastructures.pair.Pair;

/**
 * A Pair that represents a distance. Useful for path planning algorithms
 * in the graph.
 * @author Wendy-Beth Minton
 */
 public class DistancePair<T> extends Pair<T, Double>
     implements Comparable<DistancePair<T>>
 {

   /**
    * The constructor builds a new pair with the given label
    * and distance.
    * @param label the vertex's label.
    * @param distance the distance to the vertex label.
    */
   public DistancePair(T label, Double distance)
   {
     super(label, distance);
   }

   /**
    * Compare this distance pair to {@code other}.
    * @return a number less than zero if this is smaller, zero if this
    * is equal to other, and greater than zero if this is greater than
    * other.
    */
   public int compareTo(DistancePair<T> other)
   {
     return Double.compare(this.getSecond(), other.getSecond());
   }
 }
