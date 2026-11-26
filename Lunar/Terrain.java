import java.util.Random;

public class Terrain
{
    private int[] ground; //SAdsada
    private int platformCenter = 50;
    private int platformWidth = 10;

    public Terrain()
    {
        ground = new int[100];

        Random r = new Random();

        int h = 20;

        for(int i = 0; i < ground.length; i++)
        {
            if(i >= platformCenter - platformWidth / 2 &&
               i <= platformCenter + platformWidth / 2)
            {
                ground[i] = h;
            }
            else
            {
                h += r.nextInt(5) - 2;

                if(h < 5)
                    h = 5;

                if(h > 40)
                    h = 40;

                ground[i] = h;
            }
        }
    }

    public int getHeight(int x)
    {
        if(x < 0)
            x = 0;

        if(x >= ground.length)
            x = ground.length - 1;

        return ground[x];
    }

    public int getPlatformCenter()
    {
        return platformCenter;
    }

    public int getPlatformWidth()
    {
        return platformWidth;
    }
}