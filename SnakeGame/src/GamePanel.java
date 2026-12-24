import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.File;
import java.util.ArrayList;
import java.util.Random;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.JPanel;
import javax.swing.Timer;

public class GamePanel extends JPanel implements ActionListener, KeyListener {
	private int screenWidth = 600;
	private int screenHeight = 600;
	private int unitSize = 25;
	private int delay = 150;

	private Timer gameTimer;
	private Snake snake;
	private Snake snake2;
	private ArrayList<Food> food;
	private ArrayList<Obstacle> obstacles;
	private ArrayList<PowerUp> powerUps;
	private boolean gameOver = false;
	GameFrame frame;
	boolean check20 = true;
	boolean check40 = true;
	boolean multi;
	int winner = 0;

	public GamePanel(GameFrame frame, boolean multi) {
		this.frame = frame;
		this.setPreferredSize(new Dimension(screenWidth, screenHeight));
		this.setBackground(Color.black);
		this.setFocusable(true);
		this.addKeyListener(this);
		this.multi = multi;
		startGame();
	}

	public Snake getSnake() {
		return snake;
	}

	public Snake getSnake2() {
		return snake2;
	}

	public ArrayList<Food> getFood() {
		return food;
	}

	public ArrayList<Obstacle> getObstacles() {
		return obstacles;
	}

	public ArrayList<PowerUp> getPowerUps() {
		return powerUps;
	}

	public void startGame() {
		snake = new Snake(unitSize, 100, 100);
		if (multi) {
			snake2 = new Snake(unitSize, 100, 300);
		}
		food = new ArrayList<Food>();
		food.add(new Food(unitSize, screenWidth, screenHeight, this));
		obstacles = new ArrayList<>();
		powerUps = new ArrayList<>();
		spawnObstacles();
		spawnPowerUps();
		for (Food f : food) {
			f.spawn();
		}
		gameTimer = new Timer(delay, this);
		gameTimer.start();
	}

	public void paintComponent(Graphics g) {
		super.paintComponent(g);

		snake.draw(g);
		if (multi)
			snake2.draw(g);
		for (Food f : food) {
			f.draw(g);
		}

		for (Obstacle o : obstacles)
			o.draw(g);
		for (PowerUp p : powerUps)
			p.draw(g);
		if(!multi) ScoreManager.draw(g);
		if (gameOver)
			drawGameOver(g);
	}

	public void drawGameOver(Graphics g) {
		g.setColor(Color.red);
		g.setFont(new Font("Arial", Font.BOLD, 40));
		FontMetrics metrics = getFontMetrics(g.getFont());
		g.drawString("Game Over", (screenWidth - metrics.stringWidth("Game Over")) / 2, screenHeight / 3);
		if (multi)
			g.drawString("Player " + winner + " Wins!",
					(screenWidth - metrics.stringWidth("Player " + winner + " Wins!")) / 2, 2 * screenHeight / 3);
		endGame();
	}

	public void actionPerformed(ActionEvent e) {
		if (!gameOver) {
			switch (snake.getDirection()) {
			case "U":
				if (snake.getHead().getKey().y - unitSize < 0) {
					gameOver = true;
					winner = 2;
				}
				break;
			case "D":
				if (snake.getHead().getKey().y + unitSize >= screenHeight) {
					gameOver = true;
					winner = 2;
				}
				;
				break;
			case "L":
				if (snake.getHead().getKey().x - unitSize < 0) {
					gameOver = true;
					winner = 2;
				}
				break;
			case "R":
				if (snake.getHead().getKey().x + unitSize >= screenWidth) {
					gameOver = true;
					winner = 2;
				}
				break;
			}
			if (multi) {
				switch (snake2.getDirection()) {
				case "U":
					if (snake2.getHead().getKey().y - unitSize < 0) {
						gameOver = true;
						winner = 1;
					}
					break;
				case "D":
					if (snake2.getHead().getKey().y + unitSize >= screenHeight) {
						gameOver = true;
						winner = 1;
					}
					;
					break;
				case "L":
					if (snake2.getHead().getKey().x - unitSize < 0) {
						gameOver = true;
						winner = 1;
					}
					break;
				case "R":
					if (snake2.getHead().getKey().x + unitSize >= screenWidth) {
						gameOver = true;
						winner = 1;
					}
					break;
				}
			}
			snake.move();
			if (multi)
				snake2.move();
			for (Food f : food) {
				if (snake.getHead().getKey().equals(f.getPosition())) {
					snake.grow();
					f.spawn();
					ScoreManager.increaseScore();
				}
				if(multi && snake2.getHead().getKey().equals(f.getPosition())){
					snake2.grow();
					f.spawn();
				}
			}
			for (PowerUp p : powerUps) {
				if (snake.getHead().getKey().equals(p.getPosition())) {
					p.spawn();
					p.applyEffect(snake);
				}
				if(multi && snake2.getHead().getKey().equals(p.getPosition())){
					snake2.grow();
					p.spawn();
				}
			}
			for (Obstacle o : obstacles) {
				if (snake.getHead().getKey().equals(o.getPosition())) {
					gameOver = true;
					winner = 2;
				}
				if (multi && snake2.getHead().getKey().equals(o.getPosition())) {
					gameOver = true;
					winner = 1;
				}
			}
			if (snake.checkSelfCollision()) {
				gameOver = true;
				winner = 2;
			}
			if (multi && snake2.checkSelfCollision()) {
				gameOver = true;
				winner = 1;
			}
			if (multi && snake.checkCollision(snake2)) {
				gameOver = true;
				winner = 2;
			}
			if (multi && snake2.checkCollision(snake)) {
				gameOver = true;
				winner = 1;
			}
			if (ScoreManager.getScore() == 20 && check20) {
				spawnObstacles();
				check20 = false;
			}
			if (ScoreManager.getScore() == 40 && check40) {
				spawnObstacles();
				check40 = false;
			}
			repaint();
		}
	}

	public void endGame() {
		gameTimer.stop();
		gameOver = false;
		ScoreManager.saveHighScore();
		int score = ScoreManager.getScore();
		Timer restartTimer = new Timer(2000, e -> {
			frame.dispose();
			new MenuFrame(score, ScoreManager.getHighScore());
		});
		restartTimer.setRepeats(false);
		restartTimer.start();
		ScoreManager.resetScore();

	}

	public void keyPressed(KeyEvent e) {
		snake.changeDirection(e.getKeyCode());
		if(multi) snake2.changeDirection2(e.getKeyCode());
	}

	public void keyReleased(KeyEvent e) {
	}

	public void keyTyped(KeyEvent e) {
	}

	private void spawnObstacles() {
		Random random = new Random();
		obstacles.add(new Obstacle(new Point(random.nextInt(screenWidth / unitSize) * unitSize,
				random.nextInt(screenHeight / unitSize) * unitSize), unitSize));
		obstacles.add(new Obstacle(new Point(random.nextInt(screenWidth / unitSize) * unitSize,
				random.nextInt(screenHeight / unitSize) * unitSize), unitSize));
	}

	private void spawnPowerUps() {
		powerUps.add(new PowerUp(new Point(300, 300), unitSize, this));
	}
	
	public void changeSpeed() {
		if (delay > 30) {
			delay -= 5;
			gameTimer.setDelay(delay);
		}
	}

	public int getScreenWidth() {
		return screenWidth;
	}

	public int getScreenHeight() {
		return screenHeight;
	}

	public void makeNewFood() {
		food.add(new Food(unitSize, screenWidth, screenHeight, this));
		food.getLast().spawn();
	}
}