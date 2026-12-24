import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.Random;

import javax.imageio.ImageIO;

public class PowerUp {
	private GamePanel gamePanel;
	private Point position;
	private int unitSize;
	private Random random;
	private Image image;

    public PowerUp(Point position, int unitSize, GamePanel gamePanel) {
        this.position = position;
        this.unitSize = unitSize;
        this.gamePanel = gamePanel;
        random = new Random();
        try {
			image = ImageIO.read(new File("PowerUp.png"));
		} catch (IOException e) {
			e.printStackTrace();
		}
    }
    
    public void spawn() {
    	while(true) {
    		int x = random.nextInt(gamePanel.getScreenWidth() / unitSize) * unitSize;
            int y = random.nextInt(gamePanel.getScreenHeight() / unitSize) * unitSize;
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
            
            for(Food s : gamePanel.getFood()) {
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

    public void applyEffect(Snake snake) {
        gamePanel.changeSpeed();
        gamePanel.makeNewFood();
    }

    public void draw(Graphics g) {
    	Graphics2D g2d = (Graphics2D)g;
    	g2d.drawImage(image, position.x, position.y, unitSize, unitSize, null);
    }
}