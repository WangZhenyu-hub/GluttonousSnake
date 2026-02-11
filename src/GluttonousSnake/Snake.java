package GluttonousSnake;

import java.util.ArrayList;
public class Snake {
    private static ArrayList<Point> al;
    public Snake(){
        al=new ArrayList<>();
        Point p1= new Point(10,15);
        al.add(p1);
        p1=new Point(10,14);
        al.add(p1);
    }
    public void eat(Point p){
        al.add(p);
    }
    public void notEat(Point p){
        al.remove(0);
        al.add(p);
    }
    public boolean weatherOverlap(int xx,int yy){
        Point point = new Point(xx, yy);
        return al.contains(point);
    }
    public boolean weatherEat(Point head,Food f){
        return head.getX()== f.getX() && head.getY()==f.getY();
    }
    public void update(Point newHead,Food food){
        if(weatherEat(newHead,food)){
            eat(newHead);
        }
        else notEat(newHead);
    }
}
