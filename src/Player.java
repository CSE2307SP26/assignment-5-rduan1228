import java.awt.Color;
import java.awt.event.KeyEvent;

import edu.princeton.cs.introcs.StdDraw;

public class Player {

    private static final double SPEED = 0.01;

    private double playerX;
    private double playerY;

    public Player() {
        reset();
    }

    public void reset() {
        playerX = 0.5;
        playerY = 0.5;
    }

    public void handleInput() {
        if (StdDraw.isKeyPressed(KeyEvent.VK_W)) {
            playerY += SPEED;
        }
        if (StdDraw.isKeyPressed(KeyEvent.VK_S)) {
            playerY -= SPEED;
        }
        if (StdDraw.isKeyPressed(KeyEvent.VK_A)) {
            playerX -= SPEED;
        }
        if (StdDraw.isKeyPressed(KeyEvent.VK_D)) {
            playerX += SPEED;
        }
        if (playerX > 1) {
            playerX = 1;
        }
        if (playerX < 0) {
            playerX = 0;
        }
        if (playerY > 1) {
            playerY = 1;
        }
        if (playerY < 0) {
            playerY = 0;
        }
    }

    public void draw() {
        StdDraw.setPenColor(Color.BLACK);
        StdDraw.filledCircle(playerX, playerY, Ball.RADIUS);
    }

    public double getX() { return playerX; }
    public double getY() { return playerY; }
}