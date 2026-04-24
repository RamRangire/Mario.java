import java.awt.*;
import java.awt.event.*;

  public class MarioGame extends Panel implements KeyListener, Runnable
{

    int marioX = 100;
    int marioY = 300;
    int blockX =300;
    int blockY =250;
    int blockWidth =40;
    int blockHeight =40;
    int velocityY = 0;
    boolean jumping = false;

    Thread gameThread;

    public MarioGame()
    {
        Frame frame = new Frame("Mario Game");

        frame.setSize(800, 500);
        frame.add(this);
        frame.addKeyListener(this);
        frame.setVisible(true);


        frame.addWindowListener(new WindowAdapter()
        {
            public void windowClosing(WindowEvent e)
            {
                System.exit(0);
            }
        });


        gameThread = new Thread(this);
        gameThread.start();
    }


    public void run() {
        while (true) {

            velocityY += 1;
            marioY += velocityY;


            if (marioY >= 300) {
                marioY = 300;
                velocityY = 0;
                jumping = false;
            }

            repaint();

            try {
                Thread.sleep(20);
            } catch (Exception e) {}
        }
    }


    public void paint(Graphics g)
    {

        g.setColor(Color.CYAN);
        g.fillRect(0, 0, 800, 500);


        g.setColor(Color.GREEN);
        g.fillRect(0, 350, 800, 150);


        g.setColor(Color.RED);
        g.fillRect(marioX, marioY, 30, 50);
        g.setColor(Color.BLUE);
        g.fillRect(blockX,blockY,blockWidth,blockHeight              );

   }


    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        if (key == KeyEvent.VK_LEFT) {
            marioX -= 10;
        }
        if (key == KeyEvent.VK_RIGHT) {
            marioX += 10;
        }
        if (key == KeyEvent.VK_SPACE && !jumping) {
            velocityY = -15;
            jumping = true;
        }
    }

    public void keyReleased(KeyEvent e) {}
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        new MarioGame();
    }
}