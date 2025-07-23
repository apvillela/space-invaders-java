package ifsc.poo;

import java.awt.Graphics;
import java.awt.Image;
import java.util.LinkedList;
import java.util.List;

public class Jogador extends Entidade {
    private final int velocidade;
    private final Image sprite;
    private final int limiteMinX;
    private final int limiteMaxX;
    private final int playerId;
    private final List<Projetil> projeteis;

    public Jogador(int xInicial, int yInicial, int largura, int altura,
                   int velocidade, Image sprite,
                   int limiteMinX, int limiteMaxX,
                   int playerId) {
        super(xInicial, yInicial, largura, altura);
        this.velocidade = velocidade;
        this.sprite = sprite;
        this.limiteMinX = limiteMinX;
        this.limiteMaxX = limiteMaxX;
        this.playerId = playerId;
        this.projeteis = new LinkedList<>();
    }

    @Override
    public void renderizar(Graphics g) {
        g.drawImage(sprite, x, y, largura, altura, null);
        projeteis.forEach(p -> p.renderizar(g));
    }

    public void moverEsquerda() {
        if (x - velocidade >= limiteMinX) {
            x -= velocidade;
        }
    }

    public void moverDireita() {
        if (x + velocidade + largura <= limiteMaxX) {
            x += velocidade;
        }
    }

    public void atirar(int larguraProjetil, int alturaProjetil, int velocidadeProjetil) {
        int projX = x + (largura * 15 / 32);
        int projY = y;
        Projetil novo = new Projetil(projX, projY, larguraProjetil, alturaProjetil, velocidadeProjetil, playerId);
        projeteis.add(novo);
    }

    public void atualizarProjeteis(int alturaTela) {
        projeteis.forEach(Projetil::mover);
        projeteis.removeIf(p -> p.isOffScreen(alturaTela) || p.isUsado());
    }

    public List<Projetil> getProjeteis() {
        return projeteis;
    }

    public int getPlayerId() { return playerId; }
}
