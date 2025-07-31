package ifsc.poo;

import java.util.List;

public abstract class Entidade implements Renderable {
    protected int x, y;
    protected int largura, altura;

    public Entidade(int x, int y, int largura, int altura) {
        setX(x);
        setY(y);
        setLargura(largura);
        setAltura(altura);
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getLargura() { return largura; }
    public int getAltura() { return altura; }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setLargura(int largura) {
        this.largura = largura;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }

    public void mover(int deltaX, int deltaY) {
        setX(getX() + deltaX);
        setY(getY() + deltaY);
    }

    public boolean colideCom(Entidade outra) {
        if (outra == null) {
            return false;
        }
        return this.getX() < outra.getX() + outra.getLargura() &&
               this.getX() + this.getLargura() > outra.getX() &&
               this.getY() < outra.getY() + outra.getAltura() &&
               this.getY() + this.getAltura() > outra.getY();
    }

    public static int processarColisaoProjetilAlien(List<Projetil> projeteis, List<Alien> aliens) {
        int pontos = 0;
        for (Projetil proj : projeteis) {
            if (proj != null && !proj.isUsado()) {
                for (Alien alien : aliens) {
                    if (alien != null && alien.estaVivo() && proj.colideCom(alien)) {
                        proj.marcarComoUsado();
                        alien.receberDano(1);
                        if (!alien.estaVivo()) {
                            pontos += alien.calcularPontos();
                        }
                        break;
                    }
                }
            }
        }
        return pontos;
    }

    public static boolean verificarColisaoJogadorAlien(Jogador jogador, List<Alien> aliens) {
        if (jogador == null || aliens == null) {
            return false;
        }
        
        for (Alien alien : aliens) {
            if (alien != null && alien.estaVivo() && jogador.colideCom(alien)) {
                return true;
            }
        }
        return false;
    }
} 