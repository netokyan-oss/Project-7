package datastructures.priorityqueue;

import datastructures.heap.MaxHeap;

/**
 * An implementation of a priority queue using a max heap.
 * @author Wendy-Beth Minton
 */
 public class HeapPriorityQueue<T extends Comparable<? super T>>
   implements PriorityQueueInterface<T>
{
  private MaxHeap<T> heap;

  /**
   * Constructs a new heap based priority queue.
   */
  public HeapPriorityQueue()
  {
    heap = new MaxHeap<T>();
  }

  /**
   * Adds an entry {@code entry} to the priority queue.
   * @param entry the object to be added.
   */
  public void add(T entry)
  {
    heap.add(entry);
  }

  /**
   * Removes and returns the entry with the highest priority.
   * @return the entry at the head of the queue or null, if no entry
   * is in the queue.
   * @throws EmptyQueueException if the queue is empty.
   */
  public T remove() throws EmptyQueueException
  {
    if (heap.isEmpty())
      throw new EmptyQueueException();

    return heap.removeMax();
  }

  /**
   * Retrieves the entry at with the highest priority from the queue.
   * @return the entry with highest priority or null if the queue is empty.
   * @throws EmptyQueueException if the queue is empty.
   */
  public T peek() throws EmptyQueueException
  {
    if (heap.isEmpty())
      throw new EmptyQueueException();
      
    return heap.getMax();
  }

  /**
   * Determines the size of the queue.
   * @return a positive integer representing the number of entries in
   * the queue.
   */
  public int getSize()
  {
    return heap.getSize();
  }

  /**
   * Determines if the queue is empty.
   * @return true if the queue is empty; otherwise, false.
   */
  public boolean isEmpty()
  {
    return heap.isEmpty();
  }

  /**
   * Removes all entries form the priority queue.
   */
  public void clear()
  {
    heap.clear();
  }
}
