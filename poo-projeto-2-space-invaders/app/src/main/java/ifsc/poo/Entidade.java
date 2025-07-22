package ifsc.poo;

import java.awt.Graphics;

public abstract class Entidade {
    protected int x, y;
    protected int largura, altura;

    public Entidade(int x, int y, int largura, int altura) {
        this.x = x;
        this.y = y;
        this.largura = largura;
        this.altura = altura;
    }

    public abstract void renderizar(Graphics g);

    public int getX() { return x; }
    public int getY() { return y; }
    public int getLargura() { return largura; }
    public int getAltura() { return altura; }

    public boolean colideCom(Entidade outra) {
        return this.x < outra.x + outra.largura &&
               this.x + this.largura > outra.x &&
               this.y < outra.y + outra.altura &&
               this.y + this.altura > outra.y;
    }
} 