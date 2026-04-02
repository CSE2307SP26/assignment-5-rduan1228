import java.awt.Color;
import edu.princeton.cs.introcs.StdDraw;

public class Ball {

    static final double RADIUS = 0.025;
    private static final double MIN_SPEED = 0.005;
    private static final double MAX_SPEED = 0.01;

    private double ballX;
    private double ballY;
    private double ballVelocityX;
    private double ballVelocityY;

    public Ball() {
        ballX = Math.random();
        ballY = Math.random();
        ballVelocityX = randomSpeed();
        ballVelocityY = randomSpeed();
    }

    private double randomSpeed() {
        return Math.random() * (MAX_SPEED - MIN_SPEED) + MIN_SPEED;
    }

    public void update() {
        ballX += ballVelocityX;
        ballY += ballVelocityY;
        if (ballX + RADIUS > 1 || ballX - RADIUS < 0) ballVelocityX = -ballVelocityX;
        if (ballY + RADIUS > 1 || ballY - RADIUS < 0) ballVelocityY = -ballVelocityY;
    }

    public void bounceOffBall(Ball other) {
        double distance = Math.sqrt(Math.pow(ballX - other.ballX, 2) + Math.pow(ballY - other.ballY, 2));
        if (distance < 2 * RADIUS) {
            ballVelocityX = -ballVelocityX;
            ballVelocityY = -ballVelocityY;
        }
    }

    public boolean isCollidingWith(double otherX, double otherY) {
        double distance = Math.sqrt(Math.pow(ballX - otherX, 2) + Math.pow(ballY - otherY, 2));
        return distance < 2 * RADIUS;
    }

    public void draw() {
        StdDraw.setPenColor(Color.RED);
        StdDraw.filledCircle(ballX, ballY, RADIUS);
    }

    public double getX() { return ballX; }
    public double getY() { return ballY; }
}