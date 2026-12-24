import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Point;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.util.LinkedList;

import javax.imageio.ImageIO;

public class Snake {
    private LinkedList<Pair<Point, String>> body;
	private int unitSize;
    private String direction = "R";
    private boolean growing = false;
    private int speed = 1;
    private Image image;

    public Snake(int unitSize, int posX, int posY) {
        this.unitSize = unitSize;
        body = new LinkedList<>();
        body.add(new Pair<>(new Point(posX, posY), direction));
        try {
			image = ImageIO.read(new File("SnakeRight.png"));
		} catch (IOException e) {
			e.printStackTrace();
		}
    }

    public void move() {
        Point head = getHead().getKey();
        Point newHead = new Point(head);
        switch (direction) {
            case "U" -> newHead.y -= unitSize;
            case "D" -> newHead.y += unitSize;
            case "L" -> newHead.x -= unitSize;
            case "R" -> newHead.x += unitSize;
        }
        body.addFirst(new Pair<>(newHead, direction));
        if (!growing) {
            body.removeLast();
        } else {
            growing = false;
        }
    }

    public void grow() {
        growing = true;
    }

    public Pair<Point, String> getHead() {
        return body.getFirst();
    }
    
    public LinkedList<Pair<Point, String>> getBody() {
		return body;
	}
    
    public void drawHead(Graphics g) {
    	Graphics2D g2d = (Graphics2D)g;
    	g2d.drawImage(image, getHead().getKey().x, getHead().getKey().y, unitSize, unitSize, null);
    }

    public void draw(Graphics g) {
        g.setColor(Color.green);
        drawHead(g);
        boolean check = true;
        for (Pair<Point, String> p : body) {
        	if(check) {
        		check = false;
        		continue;
        	}
        	if(p.getValue().equals("R") || p.getValue().equals("L")) {
        		g.fillRect(p.getKey().x, p.getKey().y+unitSize/4, unitSize, unitSize/2);
        	}else {
        		g.fillRect(p.getKey().x+unitSize/4, p.getKey().y, unitSize/2, unitSize);
        	}
        }
    }

    public boolean checkSelfCollision() {
        Point head = getHead().getKey();
        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i).getKey())) return true;
        }
        return false;
    }

    public void changeDirection(int keyCode) {
        switch (keyCode) {
            case KeyEvent.VK_LEFT -> {
                if (!direction.equals("R")) {
                	direction = "L";
                	try {
            			image = ImageIO.read(new File("SnakeLeft.png"));
            		} catch (IOException e) {
            			e.printStackTrace();
            		}
                }
            }
            case KeyEvent.VK_RIGHT -> {
                if (!direction.equals("L")) {
                	direction = "R";
                	try {
            			image = ImageIO.read(new File("SnakeRight.png"));
            		} catch (IOException e) {
            			e.printStackTrace();
            		}
                }
            }
            case KeyEvent.VK_UP -> {
                if (!direction.equals("D")) {
                	direction = "U";
                	try {
            			image = ImageIO.read(new File("SnakeUp.png"));
            		} catch (IOException e) {
            			e.printStackTrace();
            		}
                }
            }
            case KeyEvent.VK_DOWN -> {
                if (!direction.equals("U")) {
                	direction = "D";
                	try {
            			image = ImageIO.read(new File("SnakeDown.png"));
            		} catch (IOException e) {
            			e.printStackTrace();
            		}
                }
            }
        }
    }
    
    public void changeDirection2(int keyCode) {
        switch (keyCode) {
            case KeyEvent.VK_A -> {
                if (!direction.equals("R")) {
                	direction = "L";
                	try {
            			image = ImageIO.read(new File("SnakeLeft.png"));
            		} catch (IOException e) {
            			e.printStackTrace();
            		}
                }
            }
            case KeyEvent.VK_D -> {
                if (!direction.equals("L")) {
                	direction = "R";
                	try {
            			image = ImageIO.read(new File("SnakeRight.png"));
            		} catch (IOException e) {
            			e.printStackTrace();
            		}
                }
            }
            case KeyEvent.VK_W -> {
                if (!direction.equals("D")) {
                	direction = "U";
                	try {
            			image = ImageIO.read(new File("SnakeUp.png"));
            		} catch (IOException e) {
            			e.printStackTrace();
            		}
                }
            }
            case KeyEvent.VK_S -> {
                if (!direction.equals("U")) {
                	direction = "D";
                	try {
            			image = ImageIO.read(new File("SnakeDown.png"));
            		} catch (IOException e) {
            			e.printStackTrace();
            		}
                }
            }
        }
    }
    
    public String getDirection() {
    	return direction;
    }

	public boolean checkCollision(Snake snake) {
		for(Pair<Point, String> p : snake.getBody()) {
			if(this.getHead().getKey().x == p.getKey().x && this.getHead().getKey().y == p.getKey().y) {
				return true;
			}
		}
		return false;
	}
}