package GluttonousSnake;

import javax.swing.*;
import java.util.Random;
public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setBounds(10,10,600,850);
        frame.setResizable(false);//窗口大小不可变
        Snake snake = new Snake();
        Food food = new Food(snake);
        frame.add(new GamePanel(snake,food));


    }
}