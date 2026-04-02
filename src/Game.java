import java.awt.Color;
import java.util.ArrayList;
import edu.princeton.cs.introcs.StdDraw;

public class Game {

    static final int INITIAL_BALL_COUNT = 3;

    static ArrayList<Ball> balls = new ArrayList<>();
    static Player player = new Player();
    static int score = 0;
    static int highScore = 0;
    static long lastScoreTick;
    static long lastBallAdded;

    public static void main(String[] args) {
        StdDraw.enableDoubleBuffering();
        resetGame();

        while (true) {
            StdDraw.clear();

            for (Ball ball : balls) ball.update();
            for (int i = 0; i < balls.size(); i++)
                for (int j = 0; j < balls.size(); j++)
                    if (i != j) balls.get(i).bounceOffBall(balls.get(j));

            if (isPlayerHit()) resetGame();

            player.handleInput();
            updateScore();
            maybeAddNewBall();

            for (Ball ball : balls) ball.draw();
            player.draw();
            drawHUD();

            StdDraw.show();
            StdDraw.pause(10);
        }
    }

    static void resetGame() {
        balls.clear();
        for (int i = 0; i < INITIAL_BALL_COUNT; i++) balls.add(new Ball());
        player.reset();
        score = 0;
        lastScoreTick = System.currentTimeMillis();
        lastBallAdded = System.currentTimeMillis();
    }

    static boolean isPlayerHit() {
        for (Ball ball : balls) {
            if (ball.isCollidingWith(player.getX(), player.getY())) return true;
        }
        return false;
    }

    static void updateScore() {
        long now = System.currentTimeMillis();
        if (now >= lastScoreTick + 1000) {
            score++;
            if (score > highScore) highScore = score;
            lastScoreTick = now;
        }
    }

    static void maybeAddNewBall() {
        long now = System.currentTimeMillis();
        if (now >= lastBallAdded + 10000) {
            balls.add(new Ball());
            lastBallAdded = now;
        }
    }

    static void drawHUD() {
        StdDraw.setPenColor(Color.BLACK);
        StdDraw.text(0.5, 0.1, "Score: " + score + "  High Score: " + highScore);
    }
}