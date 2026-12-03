public class Lander
{
    double x = 400;
    double y = 100;

    double xVel = 0;
    double yVel = 0;

    double angle = 0;

    boolean alive = true;
    boolean landed = false;

    // pohyb a gravitacia
    public void update()
    {
        x = x + xVel;
        y = y + yVel;

        yVel = yVel + 0.05;
    }

    // motor - zrychli raketu smerom, kam je natocena
    public void thrust()
    {
        xVel = xVel + 0.1 * Math.sin(Math.toRadians(angle));
        yVel = yVel - 0.1 * Math.cos(Math.toRadians(angle));
    }

    public void rotateLeft()
    {
        angle = angle - 3;
    }

    public void rotateRight()
    {
        angle = angle + 3;
    }
}