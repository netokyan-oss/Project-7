package datastructures.graph;

import datastructures.dictionary.LinkedDictionary;
import datastructures.list.LinkedList;
import datastructures.priorityqueue.HeapPriorityQueue;
import datastructures.priorityqueue.EmptyQueueException;

/**
 * Implementation of a directed graph as an adjacency list.
 * @author Wendy-Beth Minton
 */
 public class DirectedGraph<T> implements GraphInterface<T>
 {
    private LinkedDictionary<T, Vertex<T>> vertices;
    private int edgeCount;

    /**
     * Construct a new empty digraph.
     */
     public DirectedGraph()
     {
       vertices = new LinkedDictionary<>();
       edgeCount = 0;
     }

     /**
      * Adds a vertex with label {@code label} to the graph.
      *
      * @param label a unique label for the vertex in the graph.
      * @return true if the vertex is added; otherwise, false.
      */
     public boolean addVertex(T label)
     {
       if (!vertices.contains(label))
        return vertices.add(label, new Vertex<T>(label)) == null;
       return true;
     }

     /**
      * Adds an edge from vertex {@code begin} to vertex {@code end} with
      * weight {@code weight}.
      *
      * @param begin the label of the origin vertex.
      * @param end the label of the destination vertex.
      * @param weight the weight of the edge.
      * @return true if the edge is added; otherwise, false.
      */
     public boolean addEdge(T begin, T end, double weight)
     {
       Vertex<T> beginV = vertices.getValue(begin);
       Vertex<T> endV = vertices.getValue(end);

       // If we can't find one of the end points, we can't have an edge.
       if (beginV == null || endV == null)
        return false;

       // Connect the edge.
       if (beginV.connect(endV, weight))
       {
         edgeCount++;
         return true;
       }

       return false;
     }

     /**
      * Adds an edge from vertex {@code begin} to vertex {@code end}.
      *
      * @param begin the label of the origin vertex.
      * @param end the label of the destination vertex.
      * @return true if the edge is added; otherwise, false.
      */
     public boolean addEdge(T begin, T end)
     {
       return addEdge(begin, end, 1);
     }

     /**
      * Determines if there is an edge from {@code begin} to {@code end}.
      *
      * @return true if there is an edge from {@code begin} to {@code end};
      * otherwise, false.
      */
     public boolean hasEdge(T begin, T end)
     {
        Vertex<T> beginV;

        if (vertices.isEmpty())
          return false;

        beginV = vertices.getValue(begin);

        if (beginV != null)
          return beginV.hasEdge(end);
        return false;
     }

     /**
      * Determines if the graph is empty.
      *
      * @return true if the graph is empty; otherwise, false.
      */
     public boolean isEmpty()
     {
       return vertices.isEmpty();
     }

     /**
      * Get the number of vertices in the graph.
      *
      * @return the number of vertices in the graph (greater than or
      * equal to zero).
      */
     public int getNumberOfVertices()
     {
       return vertices.getSize();
     }

     /**
      * Get the number of edges in the graph.
      *
      * @return the number of edges in the graph (greater than or
      * equal to zero).
      */
     public int getNumberOfEdges()
     {
       return edgeCount;
     }

     /**
      * Remove all vertices and edges from the graph.
      */
     public void clear()
     {
       vertices.clear();
       edgeCount = 0;
     }

     /**
      * Get the best path from a vertex with label {@code start} to
      * {@code end}. This will you the A* algorithm to find the best
      * path using the provide Heuristic.
      * @param start the label associated with the start vertex.
      * @param end the label associated with the end vertex.
      * @param h the heuristic used for estimating the distance from
      * any vertex to the end vertex.
      * @return the path from start to end or an empty list if no such
      * path exists.
      */
      @SuppressWarnings("unchecked")
      public LinkedList<T> getBestPath(T start, T end, HeuristicInterface<T> h)
      {
        LinkedList<T> path = new LinkedList<>();
        if (!vertices.contains(start) || !vertices.contains(end))
          return path;

        if (start.equals(end))
        {
          path.insert(1, start);
          return path;
        }

        HeapPriorityQueue<DistancePair<T>> fringe =
            new HeapPriorityQueue<DistancePair<T>>();
        LinkedDictionary<T, Double> costs =
            new LinkedDictionary<T, Double>();
        LinkedDictionary<T, T> predecessors =
            new LinkedDictionary<T, T>();

        costs.add(start, 0.0);
        fringe.add(new DistancePair<T>(start, -h.getDistance(start, end)));

        while (!fringe.isEmpty())
        {
          DistancePair<T> current = fringe.remove();
          T v = current.getFirst();

          if (v.equals(end))
          {
            T step = end;
            path.insert(1, step);
            while (!step.equals(start))
            {
              step = predecessors.getValue(step);
              if (step == null)
              {
                path.clear();
                return path;
              }
              path.insert(1, step);
            }
            return path;
          }

          Vertex<T> vertex = vertices.getValue(v);
          Object[] neighbors = vertex.getNeighbors();
          for (Object item : neighbors)
          {
            @SuppressWarnings("unchecked")
            T u = (T)item;
            double newCost = costs.getValue(v) + vertex.getEdgeWeight(u);
            Double oldCost = costs.getValue(u);

            if (oldCost == null || newCost < oldCost)
            {
              costs.add(u, newCost);
              predecessors.add(u, v);
              double priority = newCost + h.getDistance(u, end);
              fringe.add(new DistancePair<T>(u, -priority));
            }
          }
        }
        return path;
      }
 }
