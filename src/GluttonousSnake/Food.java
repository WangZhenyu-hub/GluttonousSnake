package GluttonousSnake;

import java.util.Random;
import java.awt.*;
public class Food {
    private Point p=new Point();
    public Food(Snake s){
        newFood(s);
    }
    public Point getP() {
        return p;
    }
    public void newFood(Snake s){
        Random r = new Random();
        do{
            p.x=(r.nextInt(20));
            p.y=(r.nextInt(30));
        }while(s.weatherOverlap(p.x,p.y));
    }
}
