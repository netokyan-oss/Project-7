package gui;

import javax.swing.JPanel;
import java.awt.image.BufferedImage;
import java.awt.Graphics;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
import datastructures.pair.Pair;

/**
 * Constructs a panel that can live inside the Screen.
 * @author Wendy-Beth Minton
 */
 public class MapPanel extends JPanel implements MouseListener
 {
   private BufferedImage map;
   private Pair<Integer, Integer> loc; 

   /**
    * Construct a new panel backed by the buffered image.
    */
   public MapPanel()
   {
     super();
     addMouseListener(this);
   }

   /**
    * Get's the next location to navigate to.
    * @return a pair representing the cell to navigate to.
    */
    public Pair<Integer, Integer> getNextLocation()
    {
      Pair<Integer, Integer> rv = loc;
      loc = null;
      return rv;
    }

   /**
    * Sets the map to the give map image.
    * @param map the current view of the dungeon.
    */
   public void setMap(BufferedImage map)
   {
     this.map = map;
   }

   /**
    * Paints the component on to the screen.
    * @param g the graphics handle.
    */
    @Override
   public void paintComponent(Graphics g)
   {
       super.paintComponent(g);

       if (this.map == null) {
           return;
       }

       g.clearRect(0,0, this.getWidth(), this.getHeight());
       g.drawImage(this.map, 0, 0, map.getWidth(), map.getHeight(), null);
   }

   /**
    * Invoked when the mouse button has been clicked on a component.
    * @param e the mouse event information.
    */
    public void mouseClicked(MouseEvent e)
    {
      loc = new Pair<Integer, Integer>(e.getX()/32, e.getY()/32);
    }

    /**
     * Invoked when the mouse button has been pressed on a component.
     * @param e the mouse event information.
     */
    public void mousePressed(MouseEvent e)
    {
      /* Empty */
    }

    /**
     * Invoked when the mouse button has been released on a component.
     * @param e the mouse event information.
     */
    public void mouseReleased(MouseEvent e)
    {
      /* Empty */
    }

    public void mouseEntered(MouseEvent e)
    {
      /* Empty */
    }

    /**
     * Invoked when the mouse exits a component.
     * @param e the mouse event information.
     */
    public void mouseExited(MouseEvent e)
    {
      /* Empty */
    }

 }
