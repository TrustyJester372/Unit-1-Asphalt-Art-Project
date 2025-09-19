import org.code.neighborhood.*;

public class SunPainter extends PainterPlus{
  // This method makes the sun painter head to the starting point of painting the sun (the yellow part)
  public void sunlocation () {
    turnRight();
    move();
    move();
    move();
    move();
    move();
    move();
    turnLeft();
    move();
    move();
    move();
    move(); 
  }
  public void paintSun(String color) {
    int count = 0;
    
    for (int i = 0; i < 7; i++) {
        paint(color);
        move();
    }
}

  /*
   * Although this code may seem intimidating, 
   it just paints an orange layer around the yellow part of the sun
   */
  public void orangePart(String color) {
    move();
    paint(color);
    turnRight();
    move();
    paint(color);
    move();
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
    turnRight();
    move();
    paint(color);
    move();
    paint(color);
    move();
    paint(color);
    move();
    paint(color);
    turnRight();
    move();
    paint(color);
    move();
    paint(color);
    move();
    paint(color);
    move();
    paint(color);
    move();
    paint(color);
    move();
    paint(color);
    move();
    paint(color);
    move();
    paint(color);
    move();
    paint(color);
    turnRight();
    move();
    paint(color);
  }

}