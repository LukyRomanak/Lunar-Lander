import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * V tejto triede sa vytvorí terén a raketa, ktorá sa ovláda cez
 * triedu Lander. 
*/
public class GamePanel extends JPanel implements ActionListener, KeyListener
{
    Lander lander = new Lander();
    Terrain terrain = new Terrain();
    Timer timer;

    // ci je klavesa prave stlacena
    boolean left = false;
    boolean right = false;
    boolean up = false;

    /** 
     * V konštruktore sa vytvorí časovač a nastavíme aby táto
     * trieda zachytávala stlačenie kláves.
    */
    public GamePanel()
    {
        setFocusable(true);
        addKeyListener(this);

        timer = new Timer(20, this);
        timer.start();
    }

    /** 
     * Každých 20ms kontroluje či hra stále beží a zavolá
     * príslušnú akciu ku stalčenej klávese.
    */
    public void actionPerformed(ActionEvent e)
    {
        if (lander.alive && !lander.landed)
        {
            if (left)
                lander.rotateLeft();
            if (right)
                lander.rotateRight();
            if (up)
                lander.thrust();

            lander.update();
            checkLanding();
        }

        repaint();
    }

    /** 
     * Kontrola či raketa neodletela mimo obrazovky a či sa raketa
     * dotkla zeme a splnila podmienky na úspešne pristátie.
    */
    public void checkLanding()
    {
        if (lander.x < 0 || lander.x > 800 || lander.y < 0)
        {
            lander.alive = false;
        }

        if (lander.y + 10 >= terrain.getSurfaceY((int) lander.x))
        {
            boolean pomaly = Math.abs(lander.yVel) < 2 && Math.abs(lander.xVel) < 1;
            boolean rovno = Math.abs(lander.angle) < 10;
            boolean naPlosine = terrain.isOnPlatform((int) lander.x);

            if (pomaly && rovno && naPlosine)
                lander.landed = true;
            else
                lander.alive = false;
        }
    }

    /** 
     * Vykresľuje cele plátno a raketu vždy pri volaní metódy repaint()
    */ 
    public void paintComponent(Graphics g)
    {
        super.paintComponent(g);

        g.setColor(Color.BLACK);
        g.fillRect(0, 0, getWidth(), getHeight());

        terrain.draw(g);

        Graphics2D g2 = (Graphics2D) g.create();
        g2.translate(lander.x, lander.y);
        g2.rotate(Math.toRadians(lander.angle));

        if (up && lander.alive && !lander.landed)
        {
            g2.setColor(Color.ORANGE);
            g2.fillRect(-4, 10, 8, 12);
        }

        if (lander.landed)
            g2.setColor(Color.GREEN);
        else if (!lander.alive)
            g2.setColor(Color.RED);
        else
            g2.setColor(Color.WHITE);

        g2.fillRect(-10, -10, 20, 20);
        g2.dispose();

        g.setColor(Color.WHITE);
        g.drawString("Rychlost: " + (int) (lander.yVel * 10) / 10.0, 10, 20);
        g.drawString("Sipky: lietanie, R: restart", 10, 40);

        if (lander.landed)
            g.drawString("USPESNE PRISTATIE!", 320, 50);

        if (!lander.alive)
            g.drawString("GAME OVER!", 350, 50);
    }

    /** 
     * Táto metóda je vyvolaná v momente keď je stlačená klávesa.
    */ 
    public void keyPressed(KeyEvent e)
    {
        if (e.getKeyCode() == KeyEvent.VK_LEFT)
            left = true;
        if (e.getKeyCode() == KeyEvent.VK_RIGHT)
            right = true;
        if (e.getKeyCode() == KeyEvent.VK_UP)
            up = true;

        if (e.getKeyCode() == KeyEvent.VK_R)
        {
            lander = new Lander();
            terrain = new Terrain();
        }
    }

    /** 
     * Táto metóda je vyvolaná v momente keď je klávesa pustená.
    */
    public void keyReleased(KeyEvent e)
    {
        if (e.getKeyCode() == KeyEvent.VK_LEFT)
            left = false;
        if (e.getKeyCode() == KeyEvent.VK_RIGHT)
            right = false;
        if (e.getKeyCode() == KeyEvent.VK_UP)
            up = false;
    }

    /** 
     * Prázdna metoda pretože ju rozhranie KeyListener vyžaduje.
    */
    public void keyTyped(KeyEvent e)
    {
    }
}