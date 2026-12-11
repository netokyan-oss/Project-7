package sprites;

import datastructures.dictionary.LinkedDictionary;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import java.io.IOException;

/**
 * This class implements a simple robot. It maintains the sprite and
 * its position in the game world.
 * @author Wendy-Beth Minton
 */
 public class Robot extends Sprite
 {
    private LinkedDictionary<String, BufferedImage> sprite;

    /**
     * Build a new adventurer with initial location given by
     * {@code xCoord} and {@code yCoord}.
     * @param xCoord the xCoordinate of the adventurer.
     * @param yCoord the yCoordinate of the adventurer.
     */
     public Robot(int xCoord, int yCoord)
     {
       super(xCoord, yCoord);
       loadRobot();
     }

     /**
      * Return the image associated with this sprite.
      * @return the associated image.
      */
     public BufferedImage getSprite()
     {
       return sprite.getValue("up");
     }

     /**
      * Get the sprite associated with the given direction.
      * @param dir the direction the robot is moving.
      * @return the image corresponding to the direction.
      */
     public BufferedImage getSprite(CardinalDir dir)
     {
       switch (dir)
       {
         case NORTH:
          return sprite.getValue("up");
         case SOUTH:
          return sprite.getValue("down");
         case EAST:
          return sprite.getValue("right");
         case WEST:
          return sprite.getValue("left");
         default:
          return null;
       }
     }

     /*************
      *
      * Private Methods
      *
      ***************/

     /**
      * Loads the robots's component images.
      */
     private void loadRobot()
     {
       BufferedImage spriteMap;
       sprite = new LinkedDictionary<>();

       try
       {
         spriteMap = ImageIO.read(new File("assets/guardBlue32.png"));
       
         sprite.add("left", spriteMap.getSubimage(0, 0, 32, 32));
         sprite.add("right", spriteMap.getSubimage(0, 32, 32, 32));
         sprite.add("down", spriteMap.getSubimage(0, 64, 32, 32));
         sprite.add("up", spriteMap.getSubimage(0, 96, 32, 32));
       }
       catch (IOException ex)
       {
         ex.printStackTrace();
       }
     }
}
