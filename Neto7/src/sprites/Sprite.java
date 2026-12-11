package sprites;

import java.awt.image.BufferedImage;
import java.awt.Image;

/**
 * Represents a game sprite.
 * @author Wendy-Beth Minton
 */
 public abstract class Sprite
 {
   private int xCoord;
   private int yCoord;

   /**
    * Constructs a new sprite a location {@code xCoord}, {@code yCoord}.
    * @param xCoord the x-coordinate of the sprite.
    * @param yCoord the y-coordinate of the sprite.
    */
   public Sprite(int xCoord, int yCoord)
   {
     this.xCoord = xCoord;
     this.yCoord = yCoord;
   }

   /**
    * Gets the sprite associated with this wrench.
    * if the wrench is held by the robot, null is
    * returned.
    * @return the image representing the wrench or null.
    */
   public abstract BufferedImage getSprite();

 /**
  * Returns value of xCoord
  * @return the x coordinate of the Device.
  */
  public int getXCoord()
  {
    return xCoord;
  }

  /**
   * Sets new value of xCoord
   * @param xCoord the new x coordinate of the Device.
   */
  public void setXCoord(int xCoord)
  {
    this.xCoord = xCoord;
  }

  /**
   * Returns value of yCoord
   * @return the y coordinate of the Device.
   */
  public int getYCoord()
  {
    return yCoord;
  }

  /**
   * Sets new value of yCoord
   * @param yCoord the new value of the y coordinate.
   */
  public void setYCoord(int yCoord)
  {
    this.yCoord = yCoord;
  }

  /**
   * Scales a buffered image to 32 x 32.
   * @param img the image to scale.
   * @return a new buffered image of the correct size.
   */
  protected BufferedImage scaleImage(BufferedImage img)
  {
    Image result = img.getScaledInstance(32, 32, Image.SCALE_DEFAULT);
    BufferedImage rv = new BufferedImage(32, 32, BufferedImage.TYPE_INT_RGB);
    rv.getGraphics().drawImage(result, 0, 0, null);
    return rv;
  }

 }
