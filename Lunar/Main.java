import javax.swing.JFrame;

public class Main {
    public Main() {
        this.zapniHru();
    }
    
    private static void zapniHru()
    {
        JFrame window = new JFrame("Lunar Lander");

        window.setSize(800, 600);
        window.setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE);

        window.add(new GamePanel());

        window.setVisible(true);
    }
}