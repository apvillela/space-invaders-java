package ifsc.poo;

import java.awt.Graphics;
import java.awt.Image;

public class Alien {
    private int x, y;
    private final int largura;
    private final int altura;
    private final int nivel;
    private int vida;
    private final Image sprite;
    private boolean vivo;

    public Alien(int x, int y, int largura, int altura, int nivel, int vida, Image sprite) {
        this.x = x;
        this.y = y;
        this.largura = largura;
        this.altura = altura;
        this.nivel = nivel;
        this.vida = vida;
        this.sprite = sprite;
        this.vivo = true;
    }

    public void mover(int deltaX, int deltaY) {
        x += deltaX;
        y += deltaY;
    }

    public void tomarDano(int dano) {
        if (!vivo) return;
        vida -= dano;
        if (vida <= 0) {
            vivo = false;
        }
    }

    public void renderizar(Graphics g) {
        if (vivo) {
            g.drawImage(sprite, x, y, largura, altura, null);
        }
    }

    public boolean isVivo() {
        return vivo;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getLargura() { return largura; }
    public int getAltura() { return altura; }

    public int getNivel() { return nivel; }
    public int getVida() { return vida; }
}
