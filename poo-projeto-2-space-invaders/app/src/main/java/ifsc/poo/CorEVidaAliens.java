package ifsc.poo;

public enum CorEVidaAliens {

    BRANCO(1, 1, "alien-white.png"),
    AMARELO(2, 2, "alien-yellow.png"),
    AZUL(3, 4, "alien-cyan.png"),
    ROSA(4, 6, "alien-magenta.png");

    private final int nivel;
    private final int pontosDeVida;
    private final String nomeSprite;

    CorEVidaAliens(int nivel, int pontosDeVida, String nomeSprite) {
        this.nivel = nivel;
        this.pontosDeVida = pontosDeVida;
        this.nomeSprite = nomeSprite;
    }

    public int getNivel() {
        return nivel;
    }

    public int getPontosDeVida() {
        return pontosDeVida;
    }

    public String getNomeSprite() {
        return nomeSprite;
    }

    public int calcularPontos() {
        return nivel * 100;
    }
} 