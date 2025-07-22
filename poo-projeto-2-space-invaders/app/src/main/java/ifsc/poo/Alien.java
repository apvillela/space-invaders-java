package ifsc.poo;

import java.awt.Graphics;
import java.awt.Image;

public class Alien extends Entidade {
    private final int nivel;
    private int vida;
    private final Image sprite;
    private boolean vivo;

    public Alien(int x, int y, int largura, int altura, int nivel, int vida, Image sprite) {
        super(x, y, largura, altura);
        this.nivel = nivel;
        this.vida = vida;
        this.sprite = sprite;
        this.vivo = true;
    }

    @Override
    public void renderizar(Graphics g) {
        if (vivo) {
            g.drawImage(sprite, x, y, largura, altura, null);
        }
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

    public boolean isVivo() {
        return vivo;
    }

    public boolean estaVivo() {
        return vivo;
    }

    public void receberDano(int dano) {
        tomarDano(dano);
    }

    public int getNivel() { return nivel; }
    public int getVida() { return vida; }
}
