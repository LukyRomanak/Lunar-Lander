import java.util.Random;
import java.awt.Graphics;
import java.awt.Color;

/** 
* Táto trieda vykresľuje náhodne terén.
*/
public class Terrain {
    private int[] ground;
    private int platformCenter;
    private int platformWidth;
    private int platformHeight;

    /** 
     * Konštruktor vytvorí a vygeneruje náhody terén.
    */
    public Terrain()
    {
        this.ground = new int[800];

        Random r = new Random();
        //nieo na generovanie toho
        platformCenter = r.nextInt(400) + 200;
        platformWidth = 80;
        
        
        int h = 450;

        for(int i = 0; i < ground.length; i++)
        {
            if(i >= platformCenter - platformWidth / 2 &&
               i <= platformCenter + platformWidth / 2)
            {
                ground[i] = platformHeight;
            }
            else
            {
                h += r.nextInt(7) - 3;

                if(h < 350)
                    h = 350;

                if(h > 570)
                    h = 40;
                    
                if(h > 570)
                    h = 570;
            }
                ground[i] = h;
            }
        }

    /** 
     * Zistí súradnicu Y.
    */
    public int getSurfaceY(int x){
        if(x <0){
            x = 0;
        }
        
        if(x >= ground.length){
            x = ground.length - 1;
        }
        return ground[x];
    }
    
    /** 
     * Zisťuje či je raketa v oblasti povrchu.
    */
    public boolean isOnPlatform(int x){
        return x>= platformCenter - platformWidth / 2 &&
                x <=platformCenter + platformWidth /2;
    }
    
    /** 
     * Vráti výšku plochy.
    */
    public int getHeight(int x){
        if(x < 0)
            x = 0;

        if(x >= ground.length)
            x = ground.length - 1;

        return ground[x];
    }

    /** 
     * Nakreslí zem a plošinu na pristávanie rakety.
    */
    public void draw(Graphics g){
        g.setColor(Color.GRAY);
        for(int i =0; i < ground.length - 1; i++){
            g.drawLine(i, ground[i], i + 1, ground [i + 1]);
        }
        g.setColor(Color.GREEN);
        g.drawLine(platformCenter - platformWidth / 2, ground[platformCenter],
                    platformCenter + platformWidth / 2, ground[platformCenter]);
    }
    
    /** 
     * Získa stred platformy.
    */
    public int getPlatformCenter()
    {
        return platformCenter;
    }

    /** 
     * Získa šírku platformy.
    */
    public int getPlatformWidth(){
        return platformWidth;
    }
    
    /** 
     * Získa výšku platformy.
    */
    public int getPlatformHeight(){
        return platformHeight;
    }
}