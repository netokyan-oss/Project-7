package gui;

import javax.swing.JFrame;
import java.awt.image.BufferedImage;
import java.awt.Dimension;
import datastructures.pair.Pair;

/**
 * Responsible for displaying the map on the screen.
 * @author Wendy-Beth Minton
 */
 public class Screen extends JFrame
 {
   private MapPanel mapPanel;       // A reference to the map Panel.

   /**
    * Default constructor that builds a screen for displaying
    * the world on the screen.
    * @param xDim the x size of the image.
    * @param yDim the y size of the image.
    */
   public Screen(int xDim, int yDim)
   {
     super("Space Ship Repair");
     mapPanel = new MapPanel();
     mapPanel.setPreferredSize(new Dimension(xDim, yDim));
     this.getContentPane().add(mapPanel);
     this.pack();
   }

   /**
    * Get's the next location to navigate to.
    * @return a pair representing the cell to navigate to.
    */
    public Pair<Integer, Integer> getNextLocation()
    {
      return mapPanel.getNextLocation();
    }

   /**
    * Update the view of the world with the new image.
    * @param img the image to update the view with.
    */
   public void updateDisplay(BufferedImage img)
   {
       mapPanel.setMap(img);
       mapPanel.repaint();
   }

 }
