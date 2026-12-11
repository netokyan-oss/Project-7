package datastructures.graph;

/**
 * An interface that describes a graph vertex.
 * @author Wendy-Beth Minton
 */
 public interface VertexInterface<T>
 {
   /**
    * Gets the vertex's label.
    *
    * @return the label associated with the vertex.
    */
   public T getLabel();

   /**
    * Connects this vertex to {@code end} with an edge.
    *
    * @param end the vertex to connect to.
    * @return true if the edge is added; otherwise, false.
    */
   public boolean connect(VertexInterface<T> end);

   /**
    * Connects this vertex to {@code end} with an edge of weight {@code weight}.
    *
    * @param end the vertex to connect to.
    * @param weight the weight of the edge.
    * @return true if the edge is added; otherwise, false.
    */
   public boolean connect(VertexInterface<T> end, double weight);

   /**
    * Determines if this vertex has at least one neighbor.
    *
    * @return true if the this vertex has a neighbor; otherwise, false.
    */
   public boolean hasNeighbor();

   /**
    * Determines if there is an edge from this vertex to {@code end}.
    *
    * @param endL the label of the vertex we may be connected to.
    * @return true if there is an edge from {@code this} vertex to
    * {@code endL}; otherwise, false.
    */
    public boolean hasEdge(T endL);


    /**
     * Get the weight of the edge from this vertex to {@code end}.
     *
     * @param endL the label of the vertex we may be connected to.
     * @return the weight of the edge from {@code this} vertex to
     * {@code endL}; otherwise, 0.
     */
     public double getEdgeWeight(T endL);

    /**
     * Marks the vertex as visited.
     */
     public void setVisited();

     /**
      * Marks the vertex as unvisited.
      */
      public void setUnvisited();

      /**
       * Determines if the node has been visited.
       *
       * @return true if the node has been visited; otherwise, false.
       */
       public boolean isVisited();

       /**
        * Gets a copy of the neighbor vertices labels.
        *
        * @return an array of Objects representing the neighboring vertices
        * labels.
        */
        public Object[] getNeighbors();
 }
