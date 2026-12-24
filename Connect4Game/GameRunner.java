import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.Timer;

public class GameRunner extends JPanel implements ActionListener {
	
	public GameRunner() {

	}
	
    public void drawFrame(Graphics g, int frameNumber, int width, int height) {
//    	Token a = new Token(50, 50, Color.BLUE);
//		a.draw(g);
		Board b = new Board();
		b.placeToken(1, 0, Color.RED, g);
    }
    
    //------ Implementation details: DO NOT EXPECT TO UNDERSTAND THIS ------
    
    
    public static void main(String[] args) {
        
        JFrame window = new JFrame("Simple Animation");
        
        GameRunner drawingArea = new GameRunner();
        
        drawingArea.setBackground(Color.WHITE);
        window.setContentPane(drawingArea);

        drawingArea.setPreferredSize(new Dimension(600,450));

        window.pack();
        window.setLocation(100,50);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(true);
        
        Timer frameTimer = new Timer(1000,drawingArea);

        window.setVisible(true);
        frameTimer.start();
       
    } // end main

    private int frameNum;
    
    public void actionPerformed(ActionEvent evt) {
        frameNum++;
        repaint();
    }
    
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawFrame(g, frameNum, getWidth(), getHeight());
    }

}
