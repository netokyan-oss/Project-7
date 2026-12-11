package spaceship;

/**
 * This class represents the information about a tile.
 * @author Wendy-Beth Minton
 */
 public class Tile
 {
   private String tileName;         // The name of the tile.
   private int xCoord;              // The x coordinate of the room.
   private int yCoord;              // The y coordinate of the room.
   private String textureName;           // The texture name.

   /**
    * The default constructor set the tile name to null, the
    * coordinate to (0, 0), and the texture to null.
    */
    public Tile()
    {
      this(null, 0, 0, null);
    }

    /**
     * Construct a new tile with name {@code tileName}, location (0, 0)
     * and no texture.
     * @param tileName the name of the tile.
     */
    public Tile(String tileName)
    {
      this (tileName, 0, 0, null);
    }

   /**
    * Sets the tile's name and location.
    * @param tileName the name of the tile.
    * @param xCoord the x coordinate of the room.
    * @param yCoord the y coordinate of the room.
    * @param textureName the identifier for the texture.
    */
   public Tile(String tileName, int xCoord, int yCoord, String textureName)
   {
     this.tileName = tileName;
     this.xCoord = xCoord;
     this.yCoord = yCoord;
     this.textureName = textureName;
   }

 /**
	* Returns value of tileName
	* @return the name of the tile.
	*/
	public String getTileName()
  {
		return tileName;
	}

	/**
	* Sets new value of the tile name.
	* @param tileName the new name of the tile.
	*/
	public void setTileName(String tileName)
  {
		this.tileName = tileName;
	}

	/**
	* Returns value of xCoord
	* @return the x coordinate of the tile.
	*/
	public int getXCoord()
  {
		return xCoord;
	}

	/**
	* Sets new value of xCoord
	* @param xCoord the new x coordinate of the tile.
	*/
	public void setXCoord(int xCoord)
  {
		this.xCoord = xCoord;
	}

	/**
	* Returns value of yCoord
	* @return the y coordinate of the tile.
	*/
	public int getYCoord()
  {
		return yCoord;
	}

	/**
	* Sets new value of yCoord
	* @param yCoord the new y coordinate of the tile.
	*/
	public void setYCoord(int yCoord)
  {
		this.yCoord = yCoord;
	}

  /**
  * Returns value of textureName
  * @return the texture name.
  */
  public String getTextureName()
  {
    return textureName;
  }

  /**
  * Sets new value of textureName
  * @param textureName the new texture name.
  */
  public void setTextureName(String textureName)
  {
    this.textureName = textureName;
  }
}
