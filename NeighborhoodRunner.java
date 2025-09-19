import org.code.neighborhood.*;

public class NeighborhoodRunner {
  public static void main(String[] args) {

    // Instantiate the sky painter // 
    
    SkyPainter skypainter = new SkyPainter();
    skypainter.setPaint(271);
    skypainter.letsPaint("navy");

    // // Instantiate the land painter 

    LandPainter landpainter = new LandPainter();
    landpainter.setPaint(48);
    landpainter.landlocation();
    landpainter.turnLeft();
    landpainter.paintbeach("wheat");

    // Instantiate the sun painter 

    SunPainter sunpainter = new SunPainter();
    
    // The yellow part of the sun 
    sunpainter.setPaint(26);
    sunpainter.sunlocation();
    sunpainter.paintSun("yellow");
    sunpainter.paint("yellow");
    sunpainter.turnRight();
    sunpainter.move();
    sunpainter.paint("yellow");
    sunpainter.move();
    sunpainter.paint("yellow");
    sunpainter.turnRight();
    sunpainter.paintSun("yellow");
    sunpainter.paint("yellow");
    sunpainter.turnRight();
    sunpainter.move();
    sunpainter.paint("yellow");
    sunpainter.turnRight();
    sunpainter.paintSun("yellow");

    // The orange part of the sun 
    sunpainter.setPaint(16);
    sunpainter.orangePart("orange");

    // Instantiate the Sea Painter

    WaterPainter seapainter = new WaterPainter();
    seapainter.locationofsea();
    seapainter.setPaint(67);
    seapainter.turnLeft();
    seapainter.paintthesea("RoyalBlue");
    seapainter.paint("RoyalBlue");
  }
}