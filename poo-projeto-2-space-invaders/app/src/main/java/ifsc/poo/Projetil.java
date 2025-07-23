package ifsc.poo;

import java.awt.Color;
import java.awt.Graphics;

public class Projetil extends Entidade implements Renderable {
    private final int velocityY;
    private boolean usado;
    private final int playerId;

    public Projetil(int x, int y, int largura, int altura, int velocityY, int playerId) {
        super(x, y, largura, altura);
        this.velocityY = velocityY;
        this.usado = false;
        this.playerId = playerId;
    }

    @Override
    public void renderizar(Graphics g) {
        if (!usado) {
            g.setColor(playerId == 1 ? Color.WHITE : Color.GREEN);
            g.fillRect(x, y, largura, altura);
        }
    }

    public void mover() {
        y += velocityY;
    }

    public boolean isOffScreen(int heightLimit) {
        return y < 0 || y > heightLimit;
    }

    public void marcarComoUsado() {
        usado = true;
    }

    public boolean isUsado() {
        return usado;
    }

    public int getPlayerId() {
        return playerId;
    }
}
