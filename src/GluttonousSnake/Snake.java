package GluttonousSnake;
import javax.swing.*;
import java.awt.*;
import java.awt.image.ImageObserver;
import java.text.AttributedCharacterIterator;
import java.util.ArrayList;
import java.util.Iterator;

public class Snake {
    private static int length;
    public  ArrayList<Point> al;
    public char direct;
    public int waitTime;
    public static int getLength() {
        return length;
    }
    public int[] ints;
    public Snake(){
        al=new ArrayList<>();
        Point p1= new Point(10,14);
        al.add(p1);
        p1=new Point(10,15);
        al.add(p1);
        p1=new Point(10,16);
        al.add(p1);
        ints=new int[2];
        waitTime=200;
        length=3;
        direct='D';
    }
    public void eat(Point p) throws GameEndException {
        if (length==600){
            throw new GameEndException();
        }
        al.add(p);
        length++;
        if(waitTime>100){
            waitTime-=10;
        }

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
        return head.x== f.getP().x && head.y==f.getP().y;
    }
    public Point getHead() {
        Iterator<Point> iterator = al.iterator();
        Point p1=new Point();
        while(iterator.hasNext()) {p1=iterator.next();}
        return p1;
    }

    public boolean update( Food food) throws GameEndException ,DieException{
        int [] aa=this.getUpdate(this.direct,ints);

        Point head=this.getHead();
        Point p1=new Point(head.x+aa[0],head.y+aa[1]);
        if(weatherEat(p1,food)){
            eat(p1);
            food.newFood(this);
        }
        else notEat(p1);
        return weatherDeath();
    }
    public int[] getUpdate(char ch,int[] ints) {
        switch (ch) {
            case 'U':
                ints[1]=-1;
                ints[0]=0;
                break;
            case 'D':
                ints[1]=1;
                ints[0]=0;
                break;
            case 'R':
                ints[0]=1;
                ints[1]=0;
                break;
            case 'L':
                ints[0]=-1;
                ints[1]=0;
                break;

        }
        return ints;
    }
    boolean weatherDeath(){
        Point head=getHead();
        Point p;
        Iterator<Point> iterator = this.al.iterator();
        while(iterator.hasNext()){
            p=iterator.next();
            if(iterator.hasNext()) {
                if (p.x == head.x && p.y == head.y) {
                    System.out.println(""+p.x+","+head.x+","+p.y+","+head.y);
                    return true;
                }
            }
            if(head.x==0||head.x==21||head.y==0||head.y==31){
                return true;
            }
        }
        return false;
    }
}
