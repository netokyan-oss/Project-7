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
 public class Device extends Sprite
 {
    private BufferedImage[] spriteStates;
    private BufferedImage repaired;
    private int currState;
    private boolean isRepaired;

    /**
     * Build a new Device with initial location given by
     * {@code xCoord} and {@code yCoord}.
     * @param xCoord the xCoordinate of the Device.
     * @param yCoord the yCoordinate of the Device.
     */
     public Device(int xCoord, int yCoord)
     {
       super(xCoord, yCoord);
       this.currState = 0;
       this.spriteStates = new BufferedImage[2];
       this.isRepaired = false;
       loadDevice();
     }

     /**
      * Get the current sprite for the device.
      * @return the image associated with the sprite.
      */
     public BufferedImage getSprite()
     {
       BufferedImage rv;
       if (!isRepaired)
       {
         rv = spriteStates[(currState + 1) % spriteStates.length];
         currState = (currState + 1) % spriteStates.length;
       }
       else
        rv = repaired;
       return rv;
     }


    /**
     * Marks the device as repaired.
     */
    public void setRepaired()
    {
      this.isRepaired = true;
    }

    /**
     * Determines if the device has been repaired.
     * @return true if the device was repaired; otherwise false.
     */
     public boolean wasRepaired()
     {
       return isRepaired;
     }

     /*************
      *
      * Private Methods
      *
      ***************/

     /**
      * Loads the Device's component images.
      */
     private void loadDevice()
     {
       BufferedImage spriteMap;
       
       try
       {
         spriteMap = ImageIO.read(new File("assets/scifi-items.png"));

         spriteStates[0] = scaleImage(spriteMap.getSubimage(288, 48, 48, 48));
         spriteStates[1] = scaleImage(spriteMap.getSubimage(288, 96, 48, 48));
         repaired = scaleImage(spriteMap.getSubimage(288, 144, 48, 48));
       }
       catch (IOException ex)
       {
         ex.printStackTrace();
       }
     }
}
