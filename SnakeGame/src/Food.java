import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.Random;

import javax.imageio.ImageIO;

public class Food {
	private Point position;
	private int unitSize, screenWidth, screenHeight;
	private Random random;
	private Image image;
	private GamePanel gamePanel;

    public Food(int unitSize, int screenWidth, int screenHeight, GamePanel gamePanel) {
        this.unitSize = unitSize;
        this.screenWidth = screenWidth;
        this.screenHeight = screenHeight;
        this.gamePanel = gamePanel;
        random = new Random();
        try {
			image = ImageIO.read(new File("Apple.png"));
		} catch (IOException e) {
			e.printStackTrace();
		}
    }

    public void spawn() {
    	while(true) {
    		int x = random.nextInt(screenWidth / unitSize) * unitSize;
            int y = random.nextInt(screenHeight / unitSize) * unitSize;
            for(Pair<Point, String> s : gamePanel.getSnake().getBody()) {
            	if(x == s.getKey().x && y == s.getKey().y) {
            		continue;
            	}
            }
            if(gamePanel.multi) {
            	for(Pair<Point, String> s : gamePanel.getSnake2().getBody()) {
                	if(x == s.getKey().x && y == s.getKey().y) {
                		continue;
                	}
                }
            }
            
            for(PowerUp s : gamePanel.getPowerUps()) {
            	if(x == s.getPosition().x && y == s.getPosition().y) {
            		continue;
            	}
            }
            for(Obstacle s : gamePanel.getObstacles()) {
            	if(x == s.getPosition().x && y == s.getPosition().y) {
            		continue;
            	}
            }
            position = new Point(x, y);
            break;
    	}
        
        
    }

    public Point getPosition() {
        return position;
    }

    public void draw(Graphics g) {
    	Graphics2D g2d = (Graphics2D)g;
    	g2d.drawImage(image, position.x, position.y, unitSize, unitSize, null);
    }
}