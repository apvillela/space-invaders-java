package ifsc.poo;


import java.awt.Graphics;
import java.awt.Image;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public class GerenciadorDeAliens {

    private final List<Alien> aliens;
    private int velocidadeX = 1;
    private final int larguraTela;
    private final int alturaTela;

    public GerenciadorDeAliens(int larguraTela, int alturaTela) {
        this.aliens = new ArrayList<>();
        this.larguraTela = larguraTela;
        this.alturaTela = alturaTela;
    }

    public void adicionarAlien(Alien alien) {
        aliens.add(alien);
    }

    public boolean atualizar(int posicaoYJogadores) {
        return moverAliens(posicaoYJogadores);
    }

    public boolean moverAliens(int posicaoYJogadores) {
        
        boolean baterNaParede = false;

        for (Alien alien : aliens) {
            if (alien.estaVivo()) {
                alien.mover(velocidadeX, 0);

                if (alien.getX() + alien.getLargura() >= larguraTela || alien.getX() <= 0) {
                    baterNaParede = true;
                }

                if (alien.getY() >= posicaoYJogadores) {
                    return true; // Game Over!
                }
            }
        }

        if (baterNaParede) {
            velocidadeX *= -1;

            for (Alien alien : aliens) {
                alien.mover(velocidadeX * 2, alien.getAltura()); // desce uma linha
            }
        }

        return false; // Jogo continua
    }

    public int verificarColisoes(List<Projetil> projeteis) {
        int pontos = 0;
        for (Projetil proj : projeteis) {
            if (!proj.isUsado()) {
                for (Alien alien : aliens) {
                    if (alien.estaVivo() && colidir(proj, alien)) {
                        proj.markUsed();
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

    private boolean colidir(Projetil p, Alien a) {
        return p.getX() < a.getX() + a.getLargura() &&
                p.getX() + p.getWidth() > a.getX() &&
                p.getY() < a.getY() + a.getAltura() &&
                p.getY() + p.getHeight() > a.getY();
    }

    public void renderizar(Graphics g) {
        for (Alien alien : aliens) {
            alien.renderizar(g);
        }
    }

    public boolean todosMortos() {
        return aliens.stream().noneMatch(Alien::estaVivo);
    }

    public void limpar() {
        aliens.clear();
    }

    public List<Alien> getAliens() {
        return aliens;
    }
}
