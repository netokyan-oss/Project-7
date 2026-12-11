package datastructures.priorityqueue;

/**
 * A basic interface for a priority queue.
 * @author Wendy-Beth Minton
 */
 public interface PriorityQueueInterface<T extends Comparable<? super T>>
 {
      /**
       * Adds an entry {@code entry} to the priority queue.
       * @param entry the object to be added.
       */
      public void add(T entry);

      /**
       * Removes and returns the entry with the highest priority.
       * @return the entry at the head of the queue or null, if no entry
       * is in the queue.
       * @throws EmptyQueueException if the queue is empty
       */
      public T remove() throws EmptyQueueException;

      /**
       * Retrieves the entry at with the highest priority from the queue.
       * @return the entry with highest priority or null if the queue is empty.
       * @throws EmptyQueueException if the queue is empty.
       */
      public T peek() throws EmptyQueueException;

      /**
       * Determines the size of the queue.
       * @return a positive integer representing the number of entries in
       * the queue.
       */
      public int getSize();

      /**
       * Determines if the queue is empty.
       * @return true if the queue is empty; otherwise, false.
       */
      public boolean isEmpty();

      /**
       * Removes all entries form the priority queue.
       */
      public void clear();
 }
