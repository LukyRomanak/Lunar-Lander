public class Lander {
    double x = 400;
    double y = 100;

    double xVel = 0;
    double yVel = 0;

    double angle = 0;

    boolean alive = true;
    boolean landed = false;

    private final double GRAVITY = 0.1;
    private final double THRUST_POWER = 0.2;
    private final double FRICTION = 0.99;

    public void update() {
        if (alive && !landed) {
            yVel += GRAVITY;

            xVel *= FRICTION;
            yVel *= FRICTION;

            x += xVel;
            y += yVel;

            if (x < 0 || x > 800 || y < 0 || y > 600) {
                alive = false; // Lander opustil obrazovku
            }
        }
    }

    public void thrust() {

        xVel += THRUST_POWER * Math.sin(Math.toRadians(angle));
        yVel -= THRUST_POWER * Math.cos(Math.toRadians(angle));
    }

    public void rotateLeft() {
        angle -= 5;
    }

    public void rotateRight() {
        angle += 5;
    }
}