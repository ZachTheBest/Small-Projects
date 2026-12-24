import javax.swing.*;

public class GameFrame extends JFrame {
    public GameFrame(boolean multi) {
        this.add(new GamePanel(this, multi));
        this.setTitle("Snake Game");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.pack();
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }
}