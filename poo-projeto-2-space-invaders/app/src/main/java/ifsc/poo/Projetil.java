package ifsc.poo;

import java.awt.Color;
import java.awt.Graphics;

public class Projetil extends Entidade {
    private final int width;
    private final int height;
    private final int velocityY;
    private boolean used;
    private final int playerId;

    public Projetil(int x, int y, int width, int height, int velocityY, int playerId) {
        super(x, y, width, height);
        this.width = width;
        this.height = height;
        this.velocityY = velocityY;
        this.used = false;
        this.playerId = playerId;
    }

    @Override
    public void renderizar(Graphics g) {
        if (!used) {
            g.setColor(playerId == 1 ? Color.WHITE : Color.GREEN);
            g.fillRect(x, y, width, height);
        }
    }

    public void move() {
        y += velocityY;
    }

    public void mover() {
        move();
    }

    public void render(Graphics g) {
        renderizar(g);
    }

    public boolean isOffScreen(int heightLimit) {
        return y < 0 || y > heightLimit;
    }

    public void markUsed() {
        used = true;
    }

    public boolean isUsado() {
        return used;
    }

    public boolean isUsed() {
        return used;
    }

    public int getWidth() { return width; }
    public int getHeight() { return height; }

    public int getPlayerId() {
        return playerId;
    }
}
