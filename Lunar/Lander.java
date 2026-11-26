public class Lander
{
    double x = 400;
    double y = 100;

    double xVel = 0;
    double yVel = 0;

    double angle = 0;

    boolean alive = true;
    boolean landed = false;
//lukas
    public void update()
    {
        x += xVel;
        y += yVel;

        yVel += 0.05; // gravitacia
    }

    public void thrust()
    {
        double power = 0.1;

        xVel += power * Math.sin(Math.toRadians(angle));
        yVel -= power * Math.cos(Math.toRadians(angle));
    }

    public void rotateLeft()
    {
        angle -= 5;
    }

    public void rotateRight()
    {
        angle += 5;
    }
}