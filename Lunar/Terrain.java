import java.awt.*;
import java.util.Random;
 
public class Terrain
{
    // 80 stlpcov, kazdy siroky 10 pixelov = 800 pixelov
    int[] ground = new int[80];
 
    // plosina je v stlpcoch 35 az 44 (x = 350 az 450)
    int platformStart = 35;
    int platformEnd = 44;
    int platformHeight = 100;
 
    public Terrain()
    {
        Random r = new Random();
        int h = 100;
 
        for (int i = 0; i < ground.length; i++)
        {
            if (i >= platformStart && i <= platformEnd)
            {
                // plosina je rovna
                ground[i] = platformHeight;
            }
            else
            {
                // vyska sa trochu nahodne zmeni
                h = h + r.nextInt(41) - 20;
 
                if (h < 60)
                    h = 60;
                if (h > 250)
                    h = 250;
 
                ground[i] = h;
            }
        }
    }
 
    // vrati y suradnicu povrchu zeme na danom x
    public int getSurfaceY(double x)
    {
        int stlpec = (int) (x / 10);
 
        if (stlpec < 0)
            stlpec = 0;
        if (stlpec > 79)
            stlpec = 79;
 
        return 600 - ground[stlpec];
    }
 
    // je dane x nad plosinou?
    public boolean isOnPlatform(double x)
    {
        return x >= platformStart * 10 && x <= (platformEnd + 1) * 10;
    }
 
    public void draw(Graphics g)
    {
        for (int i = 0; i < ground.length; i++)
        {
            g.setColor(Color.GRAY);
            g.fillRect(i * 10, 600 - ground[i], 10, ground[i]);
 
            // plosina sa vykresli modra
            if (i >= platformStart && i <= platformEnd)
            {
                g.setColor(Color.BLUE);
                g.fillRect(i * 10, 600 - ground[i], 10, 5);
            }
        }
    }
}