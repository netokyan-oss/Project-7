package datastructures.heap;

/**
 * An interface for a maximum heap.
 * @author Wendy-Beth Minton
 */
 public interface MaxHeapInterface <T extends Comparable<? super T>>
 {
    /**
     * Adds a new entry {@code entry} to the heap.
     * @param entry the entry to add to the heap.
     */
    public void add(T entry);

    /**
     * Removes and returns the maximum element from the heap.
     * @return the maximum element in the heap or null, if the heap
     * is empty.
     */
    public T removeMax();

    /**
     * Retrieves the maximum element from the heap without removing it.
     * @return the maximum element in the heap or null, if the heap is
     * empty.
     */
    public T getMax();

    /**
     * Determines if the heap is empty.
     * @return true if the heap is empty; otherwise, false.
     */
    public boolean isEmpty();

    /**
     * Get the size of the heap.
     * @return a positive integer greater than or equal to zero.
     */
    public int getSize();

    /**
     * Remove all elements from the heap.
     */
    public void clear();
 }
