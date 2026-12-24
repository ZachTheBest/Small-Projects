import java.awt.*;

public class Obstacle {
	private Point position;
	private int unitSize;
	
	public Obstacle(Point position, int unitSize) {
		this.position = position;
		this.unitSize = unitSize;
	}
	
	public Point getPosition() {
		return position;
	}
	
	public void setPosition(Point p) {
		position = p;
	}
	
	public boolean checkCollision(Point p) {
		return position.equals(p);
	}
	
	public void draw(Graphics g) {
        g.setColor(Color.gray);
        g.fillRect(position.x, position.y, unitSize, unitSize);
    }
}
