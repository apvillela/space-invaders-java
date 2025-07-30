package ifsc.poo;

import java.util.List;

public class GerenciadorDeAliens extends EntidadeManager<Alien> {

    private int velocidadeX = 1;

    public GerenciadorDeAliens(int larguraTela, int alturaTela) {
        super(larguraTela, alturaTela);
    }

    public void adicionarAlien(Alien alien) {
        adicionarEntidade(alien);
    }

    @Override
    public boolean atualizar() {
        return atualizar(0);
    }

    public boolean atualizar(int posicaoYJogadores) {
        return moverAliens(posicaoYJogadores);
    }

    public boolean moverAliens(int posicaoYJogadores) {
        boolean baterNaParede = false;

        for (Alien alien : entidades) {
            if (alien.estaVivo()) {
                alien.mover(velocidadeX, 0);

                if (alien.getX() + alien.getLargura() >= larguraTela || alien.getX() <= 0) {
                    baterNaParede = true;
                }

                if (alien.getY() >= posicaoYJogadores) {
                    return true;
                }
            }
        }

        if (baterNaParede) {
            velocidadeX *= -1;

            for (Alien alien : entidades) {
                alien.mover(velocidadeX * 2, alien.getAltura());
            }
        }

        return false;
    }

    public int verificarColisoes(List<Projetil> projeteis) {
        return CollisionManager.processarColisaoProjetilAlien(projeteis, getEntidadesInternas());
    }

    public boolean todosMortos() {
        return contarEntidades(Alien::estaVivo) == 0;
    }

    public int getVelocidadeX() {
        return velocidadeX;
    }

    public void setVelocidadeX(int velocidade) {
        this.velocidadeX = velocidade;
    }

    public int getQuantidadeAliensVivos() {
        return (int) contarEntidades(Alien::estaVivo);
    }
}
