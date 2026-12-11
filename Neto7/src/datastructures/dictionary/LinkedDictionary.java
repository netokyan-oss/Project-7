package datastructures.dictionary;

/**
 * A linked dictionary is a dictionary that uses a hash table with separate
 * chaining.
 * @author Wendy-Beth Minton
 */
 public class LinkedDictionary<K, V> implements DictionaryInterface<K, V>
 {
   private Entry<K, V>[] table;
   private int numEntries;    // Number of entries in the dictionary.

   /**
    * Creates a new dictionary with default numEntries of 11.
    * Note: for optimal use, the numEntries of the dictionary should be a prime
    * number.
    */
    public LinkedDictionary()
    {
      this(2);
    }

   /**
    * Creates a new dictionary with numEntries sz.
    *
    * @param sz the size to set the dictionary to.
    */
  @SuppressWarnings("unchecked")
   public LinkedDictionary(int sz) throws IllegalArgumentException
   {
     if (sz <= 0)
      throw new IllegalArgumentException();

     this.table = new Entry[sz];
     this.numEntries = 0;
   }

   /**
    * Adds a new entry with key {@code key} and value {@code val}.
    *
    * @param key the key associated with the entry.
    * @param val the value associated with the entry.
    * @return null if a new entry was added or the entry that was replaced.
    */
   public V add(K key, V val)
   {
     Entry<K, V> entry;
     V tmp;

     // If the key is already found in the table, replace the value
     // with the new value.
     entry = findInChain(table[getHashIndex(key)], key);
     if (entry != null)
     {
      tmp = entry.getValue();
      entry.setValue(val);
      return tmp;
     }

     // At this point we did not find the key so we must add our
     // new entry to the head of the appropriate chain.
     entry = new Entry<K, V>(key, val, table[getHashIndex(key)]);
     table[getHashIndex(key)] = entry;
     this.numEntries++;

     // If our load factor is 1/2, e need to double the
     // size of the table.
     if (getLoadFactor() > .5)
      resizeTable(2.0);

     return null;
   }

   /**
    * Removes the entry with key {@code key} from the dictionary.
    *
    * @param key the key associated with the entry to remove.
    * @return the value associated with the key or null.
    */
   public V remove(K key)
   {
     Entry<K, V> entry;
     Entry<K, V> tmp;
     Entry<K, V> prev = null;

     for (entry = table[getHashIndex(key)]; entry != null;
                entry = entry.getNext()) {
          if (entry.getKey().equals(key))
          {
              tmp = entry;
              if (prev != null)
                  prev.setNext(entry.getNext());
              else
                  table[getHashIndex(key)] = table[getHashIndex(key)].getNext();
              this.numEntries--;
              return tmp.getValue();
          }
          prev = entry;
     }
     return null;
   }

   /**
    * Gets the entry with key {@code key} from the dictionary.
    *
    * @param key the key associated with the entry to retrieve
    * @return the value associated with the key or null.
    */
   public V getValue(K key)
   {
     Entry<K, V> entry =  findInChain(table[getHashIndex(key)], key);

     if (entry != null)
        return entry.getValue();
     return null;
   }

   /**
    * Determines if the dictionary contains an entry with key {@code key}.
    *
    * @param key the key associated with the entry to find.
    * @return true if the key was found in the dictionary; otherwise, false.
    */
   public boolean contains(K key)
   {

     return findInChain(table[getHashIndex(key)], key) != null;
   }

   /**
    * Determines if the dictionary is empty.
    *
    * @return true if the dictionary is empty; otherwise, false.
    */
   public boolean isEmpty()
   {
     return this.numEntries == 0;
   }

   /**
    * Gets the number of entries of the dictionary.
    *
    * @return the number of entries currently in the dictionary.
    */
   public int getSize()
   {
     return this.numEntries;
   }

   /**
    * Removes all entries from the dictionary.
    */
   public void clear()
   {
     for (int i = 0; i < table.length; i++)
      table[i] = null;
     numEntries = 0;
   }

   /**
    * Gets all of the keys from the dictionary as an
    * array.
    *
    * @return an array of keys.
    */
    public Object[] getKeys()
    {
      Object[] keys = new Object[numEntries];
      Entry<K, V> walker;
      int keyCnt = 0;

      // Walk the chain of every bucket adding the keys to
      // the array of keys.
      for (int i = 0; i < table.length; i++)
      {
          for (walker = table[i]; walker != null; walker = walker.getNext())
            keys[keyCnt++] = walker.getKey();
      }

      return keys;
    }

    /**
     * Get the current load factor the table.
     *
     * @return the load factor.
     */
    public double getLoadFactor()
    {
      return (double)this.numEntries/(double)this.table.length;
    }

   /********
    * Private Methods
    ********/

    /**
     * Finds a location for the key {@code key}.
     *
     * @param key the key to insert.
     * @return an index in the table, a number between 0 and numEntries - 1 inclusive
     */
    private int getHashIndex(K key)
    {
      int idx = key.hashCode() % table.length;

      if (idx < 0)
        idx += table.length;

      return idx;
    }

    /**
     * Finds an entry in the chain and returns it to the caller.
     *
     * @param head the head node of the chain.
     * @param key the key to search the chain for.
     * @return the node that matches the key {@code key} or null.
     */
    private Entry<K, V> findInChain(Entry<K, V> head, K key)
    {
      Entry<K, V> walker;

      for(walker = head; walker != null; walker = walker.getNext())
        if (walker.getKey().equals(key))
          return walker;
      return null;
    }

    /**
     * Resizes the hash table by allocated a new table of size oldSize * factor
     *
     * @param factor a number greater than zero.
     */
    @SuppressWarnings("unchecked")
    private void resizeTable(double factor)
    {
      Entry<K, V>[] oldTable = table;
      Entry<K, V> walker;

      // Allocate new space for the larger table and
      // reset the number of entries to 0.
      table = new Entry[(int)Math.ceil(table.length * factor)];
      numEntries = 0;

      // Add every entry from the old table into the new table.
      for (int i = 0; i < oldTable.length; i++)
        for (walker = oldTable[i]; walker != null; walker = walker.getNext())
          add(walker.getKey(), walker.getValue());
    }


 }
