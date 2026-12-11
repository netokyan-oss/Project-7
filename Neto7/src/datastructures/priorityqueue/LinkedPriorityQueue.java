package datastructures.priorityqueue;

import datastructures.DoubleNode;

/**
 * An implementation of a chained priority queue.
 * @author Wendy-Beth Minton
 */
 public class LinkedPriorityQueue<T extends Comparable<? super T>>
     implements PriorityQueueInterface<T>
{
  private DoubleNode<T> head;
  private DoubleNode<T> tail;
  private int numEntries;

  /**
   * The default construct initializes the priority queue
   * with head and tail set to null and the number of entries
   * to zero.
   */
   public LinkedPriorityQueue()
   {
     head = null;
     tail = null;
     numEntries = 0;
   }

  /**
   * Adds an entry {@code entry} to the priority queue.
   * @param entry the object to be added.
   */
   public void add(T entry)
   {
     DoubleNode<T> newNode = new DoubleNode<T>(entry);

     // If chain is empty, insert to the
     // front of the chain.
     if (head == null)
     {
       head = newNode;
       tail = newNode;
       numEntries++;
       return;
     }

     // Find the first node that is less than the entry. We start
     // from the tail to ensure that items with equal priority maintain
     // FIFO order.
     DoubleNode<T> walker = tail;
     while (walker != null && walker.getItem().compareTo(entry) < 0)
       walker = walker.getPrev();

     // The new node is the highest priority, add it to the head of
     // the chain.
     if (walker == null)
     {
       newNode.setNext(head);
       head.setPrev(newNode);
       head = newNode;
       numEntries++;
       return;
     }

     // The new node is the lowest priority, add it to the tail of the chain.
     if (walker == tail)
     {
       newNode.setPrev(tail);
       tail.setNext(newNode);
       tail = newNode;
       numEntries++;
       return;
     }

     // The new node belongs somewhere besides the head.
     newNode.setNext(walker.getNext());
     newNode.setPrev(walker);
     walker.getNext().setPrev(newNode);
     walker.setNext(newNode);
     numEntries++;
   }

   /**
    * Removes and returns the entry with the highest priority.
    * @return the entry at the head of the queue or null, if no entry
    * is in the queue.
    * @throws EmptyQueueException if the queue is empty.
    */
    public T remove() throws EmptyQueueException
    {
      DoubleNode<T> toRemove = head;

      if (head == null)
        throw new EmptyQueueException();

      head = head.getNext();

      if (head != null)
        head.setPrev(null);

      return toRemove.getItem();
    }

    /**
     * Retrieves the entry at with the highest priority from the queue.
     * @return the entry with highest priority or null if the queue is empty.
     * @throws EmptyQueueException if the queue is empty.
     */
     public T peek() throws EmptyQueueException
     {
       if (head == null)
        throw new EmptyQueueException();
       return head.getItem();
     }

     /**
      * Determines the size of the queue.
      * @return a positive integer representing the number of entries in
      * the queue.
      */
      public int getSize()
      {
        return numEntries;
      }

      /**
       * Determines if the queue is empty.
       * @return true if the queue is empty; otherwise, false.
       */
       public boolean isEmpty()
       {
         return numEntries == 0;
       }

       /**
        * Removes all entries form the priority queue.
        */
        public void clear()
        {
          head = null;
          tail = null;
          numEntries = 0;
        }
}
