package GluttonousSnake;

import java.util.Random;

public class Food {
    private int x;
    private int y;

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void newFood(Snake s){
        Random r = new Random();
        do{
            x = r.nextInt(20);
            y = r.nextInt(30);
        }while(s.weatherOverlap(x,y));
    }
}
