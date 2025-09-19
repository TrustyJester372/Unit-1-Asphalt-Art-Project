import org.code.neighborhood.*;
/* This method has the sky painter
 get to its location
         */
public class SkyPainter extends PainterPlus {
  public void paintSky(String color) {
    while (canMove()) {
      paint(color);
      move();
    }
    
    }

  /* If the painter is facing east (to the left) 
         it'll move down to the right and face
         west (right) to prepare to paint the next line*/
  public void nextRow(String color) {
    if(isFacingEast()) {
      paint(color);
      turnRight();
      move();
      paint(color);
      turnRight();
    /* If the painter is facing west (to the right) 
         it'll move down to the right and face
         east (left) to prepare to paint the next line*/
    } else {
      paint(color);
      turnLeft();
      move();
      paint(color);
      turnLeft();
    }
  }


  public void letsPaint(String color) {
    int a = 0;
    while(a < 15) {
    paintSky(color);
    nextRow(color);
    a++;
    }
    paintSky(color);
  }
  
}