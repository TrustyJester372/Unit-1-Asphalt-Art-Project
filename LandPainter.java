import org.code.neighborhood.*;

public class LandPainter extends PainterPlus{
  // This method allows the land painter to head to its starting point 
  public void landlocation() {
    turnRight();
    while(canMove()){
      move();
    }
  }

  // This method makes the land painter paint the sand 
  public void paintbeach(String color) {
    paintLines(color);
    turnLeft();
    paint(color);
    move();
    turnLeft();
    paintLines(color);
    turnRight();
    paint(color);
    move();
    turnRight();
    paintLines(color);
    paint(color);
  }
  
}