package GluttonousSnake;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Iterator;

public class GamePanel extends JPanel implements KeyListener, ActionListener ,MouseListener{
    Snake snake;
    Food food;
    Timer timer;
    boolean isStart;
    boolean died;
    boolean begin;
    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (isStart){
        try {
            died=snake.update(food);
        } catch (GameEndException ex) {
            throw new RuntimeException(ex);

        }
        }
        else {
            paintComponent(getGraphics());
            JLabel label = new JLabel("按空格开始游戏");
            label.setVisible(true);
            this.add(label);
        }
        if(died &&begin){
            String s;
            isStart=false;
            JDialog jDialog = new JDialog();
            jDialog.setVisible(true);
            jDialog.setBounds(200,200,300,300);
            Container contentPane = jDialog.getContentPane();
            contentPane.setLayout(null);
            contentPane.setVisible(true);
            JButton button = new JButton("按下重新开始");
            button.setActionCommand("aaa");
            button.setVisible(true);
            button.setBounds(10,160,200,50);
            JLabel label1 = new JLabel("你的长度为" + Snake.getLength());
            label1.setBounds(10,10,200,50);
            label1.setVisible(true);
            JLabel label2 = new JLabel("你的得分为" + Snake.getLength()*10);
            label2.setBounds(10,70,200,50);
            label2.setVisible(true);
            contentPane.add(label1);
            contentPane.add(label2);
            contentPane.add(button);
            button.addActionListener(e1->{
                isStart = false;
                snake = new Snake();
                food = new Food(snake);
                died=false;
                timer.start();
                jDialog.dispose();
                begin=true;
            });
            begin=false;

        }
      //  System.out.println(this.snake.waitTime);
        timer=new Timer(this.snake.waitTime,this);
        repaint();

    }

    public GamePanel(Snake s, Food f){
        snake=s;
        food=f;
        isStart=false;
        begin=true;
        died=false;
        timer=new Timer(this.snake.waitTime,this);
        this.addKeyListener(this);
        this.setFocusable(true);
        timer.start();
    }
    @Override
    public void keyTyped(KeyEvent e) {

    }
    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();
        if(keyCode==KeyEvent.VK_SPACE) {
            isStart=!isStart;
        }
        else if(keyCode==KeyEvent.VK_RIGHT && snake.direct!='L') {
            this.snake.direct = 'R';
        }

        else if(keyCode==KeyEvent.VK_LEFT && snake.direct!='R') {
            this.snake.direct = 'L';
        }

        else if(keyCode==KeyEvent.VK_DOWN && snake.direct!='U') {
            this.snake.direct = 'D';
        }

        else if(keyCode==KeyEvent.VK_UP && snake.direct!='D') {
            this.snake.direct = 'U';
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {

    }
    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        g.setColor(new Color(100,100,100));
        g.fillRect(25,0,550,800);
        Iterator<Point> iterator = snake.al.iterator();
        while(iterator.hasNext()){
            Point p=iterator.next();
            if(iterator.hasNext()){
                paintBody(p,g);
            }
            else paintHead(p,g);
        }
        paintFood(food.getP(),g);
    }
    private  void paintFood(Point p,Graphics g) {
        g.setColor(Color.yellow);
        g.fillRect(p.x*25+25,p.y*25,25,25);
    }
    private  void paintHead(Point p,Graphics g) {
        g.setColor(Color.red);
        g.fillRect(p.x*25+25,p.y*25,25,25);
    }
    private  void paintBody(Point p,Graphics g) {
        g.setColor(Color.green);
        g.fillRect(p.x*25+25,p.y*25,25,25);
    }

}