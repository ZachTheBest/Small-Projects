import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MenuFrame extends JFrame implements ActionListener {
    JButton startButtonS;
    JButton startButtonM;

    public MenuFrame(int score, int hScore) {
        this.setTitle("Snake Game - Menu");
        this.setSize(600, 500);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());

        JLabel title = new JLabel("Snake Game", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 30));
        this.add(title, BorderLayout.NORTH);

        JPanel middle = new JPanel();
        middle.setLayout(new GridLayout(4, 1));
        
        JLabel instruction = new JLabel("<html>The goal of this mode is to get the highest score by collecting apples.<br>Collect the powerup bottles to go faster and spawn a new apple.<br>Use the arrow keys to turn.<br>HAVE FUN!!!</html>", SwingConstants.LEFT);
        title.setFont(new Font("SansSerif", Font.PLAIN, 20));
        middle.add(instruction);
        
        JLabel latestScore = new JLabel("Latest score:" + score + "                 High score:" + hScore);
        title.setFont(new Font("Arial", Font.PLAIN, 20));
        middle.add(latestScore);
        
        startButtonS = new JButton("Single Player");
        startButtonS.setFont(new Font("Arial", Font.PLAIN, 20));
        startButtonS.addActionListener(this);
        middle.add(startButtonS);
        this.add(middle, BorderLayout.CENTER);
        
        JPanel bottom = new JPanel();
        bottom.setLayout(new GridLayout(2, 1));
        
        JLabel instruction2 = new JLabel("<html>The goal of this mode is to get the highest score by collecting apples while sabotaging your opponent.<br>Collect the powerup bottles to go faster and spawn a new apple.<br>(Player 1) Use the WASD keys to turn. <br>(Player 2) Use the arrow keys to turn.<br>HAVE FUN!!!</html>", SwingConstants.LEFT);
        title.setFont(new Font("SansSerif", Font.PLAIN, 20));
        bottom.add(instruction2);
        
        startButtonM = new JButton("Multiplayer");
        startButtonM.setFont(new Font("Arial", Font.PLAIN, 20));
        startButtonM.addActionListener(this);
        bottom.add(startButtonM);
        this.add(bottom, BorderLayout.SOUTH);
        
        
        this.setLocationRelativeTo(null);
        this.setVisible(true);
        
        
        
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == startButtonS) {
            this.dispose();
            new GameFrame(false);
        }
        if (e.getSource() == startButtonM) {
            this.dispose();
            new GameFrame(true);
        }
    }
}