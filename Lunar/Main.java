import javax.swing.JFrame;

/** 
 * Táto trieda slúži na spustenie hry a vytvorenie plátna na
 * ktorom hra prebieha.
 */
public class Main {
    /** Konštruktor, ktorý zapne hru */
    public Main() {
        this.zapniHru();
    }
    
    /** Metóda ktorá vytovorí plátno a spustí GamePanel triedu */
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