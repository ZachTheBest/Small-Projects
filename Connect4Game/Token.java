import java.util.*;
import java.io.*;
import java.awt.*;

public class Token implements Drawable{
	private int x;
	private int y;
	private Color color;
	private int radius = 60;
	
	public Token(int x, int y, Color color) {
		this.x = x;
		this.y = y;
		this.color = color;
	}
	
	public void draw(Graphics g) {
		g.setColor(Color.BLACK);
		g.drawOval(x, y, radius, radius);
		g.setColor(color);
		g.fillOval(x, y, radius, radius);
	}

	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}

	public Color getColor() {
		return color;
	}
	
	
}
