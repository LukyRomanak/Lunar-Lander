/** 
* Táto trieda slúži na ovládanie a pohyb rakety.
*/

public class Lander
{
    double x = 400;
    double y = 100;

    double xVel = 0;
    double yVel = 0;

    double angle = 0;

    boolean alive = true;
    boolean landed = false;

    /** 
     * Konštruktor ktorý nastaví súradnice rakety.
    */
    public void update()
    {
        x = x + xVel;
        y = y + yVel;

        yVel = yVel + 0.05;
    }

    /** 
     * Metóda ktorá zrychľuje pohyb rakety.
    */
    public void thrust()
    {
        xVel = xVel + 0.1 * Math.sin(Math.toRadians(angle));
        yVel = yVel - 0.1 * Math.cos(Math.toRadians(angle));
    }

    /** 
     * Raketa sa otáča do ľavej strany.
    */
    public void rotateLeft()
    {
        angle = angle - 3;
    }

    /** 
     * Raketa sa otáča do pravej strany.
    */
    public void rotateRight()
    {
        angle = angle + 3;
    }
}