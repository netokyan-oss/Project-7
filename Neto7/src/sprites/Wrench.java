package sprites;

import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import java.io.IOException;

/**
 * This class implements a simple Device (goal). It maintains the sprite and
 * its position in the game world.
 * @author Wendy-Beth Minton
 */
 public class Wrench extends Sprite
 {
    private BufferedImage img;
    private boolean isHeld;

    /**
     * Build a new Device with initial location given by
     * {@code xCoord} and {@code yCoord}.
     * @param xCoord the xCoordinate of the Device.
     * @param yCoord the yCoordinate of the Device.
     */
     public Wrench(int xCoord, int yCoord)
     {
       super(xCoord, yCoord);
       this.isHeld = false;
       loadWrench();
     }

     /**
      * Gets the sprite associated with this wrench.
      * if the wrench is held by the robot, null is
      * returned.
      * @return the image representing the wrench or null.
      */
     public BufferedImage getSprite()
     {
       return img;
     }

    /**
     * Set the wrench as held.
     */
    public void setHeld()
    {
      this.isHeld = true;
    }

    /**
     * Determines if the wrench is held.
     * @return true if the wrench is held; otherwise, false.
     */
     public boolean wrenchHeld()
     {
       return isHeld;
     }

     /*************
      *
      * Private Methods
      *
      ***************/

     /**
      * Loads the Device's component images.
      */
     private void loadWrench()
     {
       try
       {
         img = ImageIO.read(new File("assets/wrench32.png"));
       }
       catch (IOException ex)
       {
         ex.printStackTrace();
       }
     }
}
