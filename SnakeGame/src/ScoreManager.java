import java.awt.*;

public class ScoreManager {
	private static int score = 0;
	private static int highScore = 0;
	
	public static void increaseScore() {
		score++;
	}
	
	public static void resetScore() {
		score = 0;
	}
	
	public static int getScore() {
		return score;
	}
	
	public static int getHighScore() {
		return highScore;
	}
	
	public static void saveHighScore() {
		if(highScore < score) {
			highScore = score;
		}
	}
	
	public static void draw(Graphics g) {
        g.setColor(Color.white);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 20);
    }
}
