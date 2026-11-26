import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GamePanel extends JPanel
        implements ActionListener, KeyListener
{
    private Lander lander;

    private Timer timer;

    private int platformX = 350;
    private int platformWidth = 100;
    private int groundY = 500;

    public GamePanel()
    {
        lander = new Lander();

        setFocusable(true);
        addKeyListener(this);

        timer = new Timer(20, this);
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e)
    {
        if(!lander.alive || lander.landed)
        {
            repaint();
            return;
        }

        lander.update();

        checkLanding();

        repaint();
    }

    private void checkLanding()
    {
        if(lander.y >= groundY - 10)
        {
            boolean safe =
                    Math.abs(lander.yVel) < 2 &&
                    Math.abs(lander.xVel) < 1 &&
                    Math.abs(lander.angle) < 10 &&
                    lander.x >= platformX &&
                    lander.x <= platformX + platformWidth;

            if(safe)
            {
                lander.landed = true;
            }
            else
            {
                lander.alive = false;
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g)
    {
        super.paintComponent(g);

        g.setColor(Color.BLACK);
        g.fillRect(0, 0, getWidth(), getHeight());

        g.setColor(Color.GRAY);
        g.fillRect(0, groundY, getWidth(), 100);

        g.setColor(Color.BLUE);
        g.fillRect(platformX, groundY - 5,
                platformWidth, 5);

        Graphics2D g2 =
                (Graphics2D) g.create();

        g2.translate(lander.x, lander.y);
        g2.rotate(Math.toRadians(lander.angle));

        if(lander.landed)
            g2.setColor(Color.GREEN);
        else if(!lander.alive)
            g2.setColor(Color.RED);
        else
            g2.setColor(Color.WHITE);

        g2.fillRect(-10, -10, 20, 20);

        g2.dispose();

        g.setColor(Color.WHITE);

        if(lander.landed)
        {
            g.drawString(
                "USPESNE PRISTATIE!",
                320,
                50
            );
        }

        if(!lander.alive)
        {
            g.drawString(
                "GAME OVER!",
                350,
                50
            );
        }
    }

    @Override
    public void keyPressed(KeyEvent e)
    {
        if(e.getKeyCode() == KeyEvent.VK_LEFT)
            lander.rotateLeft();

        if(e.getKeyCode() == KeyEvent.VK_RIGHT)
            lander.rotateRight();

        if(e.getKeyCode() == KeyEvent.VK_UP)
            lander.thrust();
    }

    @Override
    public void keyReleased(KeyEvent e)
    {
    }

    @Override
    public void keyTyped(KeyEvent e)
    {
    }
}