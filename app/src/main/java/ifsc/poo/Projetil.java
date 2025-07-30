package ifsc.poo;

import java.awt.Color;
import java.awt.Graphics;

public class Projetil extends Entidade implements Renderable {
    private final int velocityY;
    private boolean usado;
    private final int playerId;

    public Projetil(int x, int y, int largura, int altura, int velocityY, int playerId) {
        super(x, y, largura, altura);
        
        if (playerId <= 0) {
            throw new IllegalArgumentException("Player ID deve ser positivo: " + playerId);
        }
        if (velocityY == 0) {
            throw new IllegalArgumentException("Velocidade Y não pode ser zero");
        }
        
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
        setY(getY() + velocityY);
    }

    public boolean isOffScreen(int heightLimit) {
        if (heightLimit <= 0) {
            throw new IllegalArgumentException("Limite de altura deve ser positivo: " + heightLimit);
        }
        return getY() < 0 || getY() > heightLimit;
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

    public int getVelocityY() {
        return velocityY;
    }
}
