import org.code.neighborhood.*;

/* This method has the sea painter 
    head to it's designated location
         */

public class WaterPainter extends PainterPlus {
  public void locationofsea() {
    turnRight();
    move();
    move();
    move();
    move();
    move();
    move();
    move();
    move();
    move();
  }

  /* This method makes the sea painter
  paint the sea*/
  public void paintthesea(String color) {
    paintLines(color);
    godownonRight(color);
    paintLines(color);
    godownonLeft(color);
    paintLines(color);
    godownonRight(color);
    paintLines(color);
    
  }
}
