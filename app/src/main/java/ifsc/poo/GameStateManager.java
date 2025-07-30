package ifsc.poo;

public class GameStateManager {
    private int pontuacao;
    private boolean gameOver;
    private boolean pausado;

    public GameStateManager() {
        this.pontuacao = 0;
        this.gameOver = false;
        this.pausado = false;
    }

    public void adicionarPontos(int pontos) {
        if (pontos < 0) {
            throw new IllegalArgumentException("Pontos não podem ser negativos: " + pontos);
        }
        this.pontuacao += pontos;
    }

    public void terminarJogo() {
        this.gameOver = true;
    }

    public void reiniciarJogo() {
        this.pontuacao = 0;
        this.gameOver = false;
        this.pausado = false;
    }

    public void pausar() {
        if (gameOver) {
            throw new IllegalStateException("Não é possível pausar um jogo que já terminou");
        }
        this.pausado = true;
    }

    public void despausar() {
        this.pausado = false;
    }

    public int getPontuacao() {
        return pontuacao;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public boolean isPausado() {
        return pausado;
    }

    public boolean isJogando() {
        return !gameOver && !pausado;
    }
} 