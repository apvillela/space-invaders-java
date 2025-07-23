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