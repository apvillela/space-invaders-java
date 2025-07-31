package ifsc.poo;

import java.awt.Graphics;
import java.awt.Image;

public class Alien extends Entidade {
    private final CorEVidaAliens tipo;
    private int vidaAtual;
    private final Image sprite;
    private boolean vivo;

    public Alien(int x, int y, int largura, int altura, CorEVidaAliens tipo, Image sprite) {
        super(x, y, largura, altura);
        this.tipo = tipo;
        setVidaAtual(tipo.getPontosDeVida());
        this.sprite = sprite;
        setVivo(true);
    }

    @Override
    public void renderizar(Graphics g) {
        if (vivo) {
            g.drawImage(sprite, getX(), getY(), getLargura(), getAltura(), null);
        }
    }

    public void receberDano(int dano) {
        if (!vivo || dano <= 0) return;
        
        int novaVida = vidaAtual - dano;
        setVidaAtual(novaVida);
        
        if (vidaAtual <= 0) {
            setVivo(false);
        }
    }

    public boolean estaVivo() {
        return vivo;
    }

    public int calcularPontos() {
        return tipo.calcularPontos();
    }

    public CorEVidaAliens getTipo() {
        return tipo;
    }

    public int getNivel() { 
        return tipo.getNivel(); 
    }
    
    public int getVidaAtual() { 
        return vidaAtual; 
    }

    public int getVidaMaxima() {
        return tipo.getPontosDeVida();
    }

    public void setVidaAtual(int vida) {
        this.vidaAtual = vida;
    }
    
    public void setVivo(boolean vivo) {
        this.vivo = vivo;
    }
}
