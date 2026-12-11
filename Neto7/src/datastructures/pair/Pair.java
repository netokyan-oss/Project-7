package datastructures.pair;

/**
 * An implementation of a simple pair class. A pair is defined as
 * two elements of possible different types.
 * @author Wendy-Beth Minton
 */
 public class Pair<F, S>
 {
   private F first;       // First element of the pair.
   private S second;      // Second element of the pair.


   /**
    * Constructs an empty pair.
    */
   public Pair()
   {
     this(null, null);
   }

   /**
    * Constructs a pair.
    * @param first the first element in the pair.
    * @param second the second element in the pair.
    */
   public Pair(F first, S second)
   {
     this.first = first;
     this.second = second;
   }

	/**
	* Returns value of first element in the pair.
	* @return the first element of the pair.
	*/
	public F getFirst()
  {
		return first;
	}

	/**
	* Sets new value of the first element.
	* @param first the first element in the pair.
	*/
	public void setFirst(F first)
  {
		this.first = first;
	}

	/**
	* Returns value of the second element in the pair.
	* @return the value of the second element.
	*/
	public S getSecond()
  {
		return second;
	}

	/**
	* Sets new value of the second element.
	* @param second the value of the second element.
	*/
	public void setSecond(S second)
  {
		this.second = second;
	}

  /**
   * Converts the pair to a string representation.
   * @return a string representation of the pair.
   */
   @Override
   public String toString()
   {
     return "(" + first + ", " + second + ")";
   }

   /**
    * Determines if this pair is equal to the other.
    * @return true if the pairs are equal, false otherwise.
    */
    @Override
    public boolean equals(Object o)
    {
      if (!(o instanceof Pair))
        return false;

      @SuppressWarnings("unchecked")
      Pair<F, S> other = (Pair<F, S>)o;

      return other.getFirst().equals(first) && other.getSecond().equals(second);
    }

}
