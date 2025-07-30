package ifsc.poo;

public class GameConfig {
    public static final int TILE_SIZE = 32;
    public static final int COLUNAS = 16;
    public static final int LINHAS = 16;
    public static final int LARGURA_TELA = TILE_SIZE * COLUNAS;
    public static final int ALTURA_TELA = TILE_SIZE * LINHAS;
    public static final int FPS = 60;
    public static final int VELOCIDADE_JOGADOR = TILE_SIZE;
    public static final int LARGURA_PROJETIL = TILE_SIZE / 8;
    public static final int ALTURA_PROJETIL = TILE_SIZE / 2;
    public static final int VELOCIDADE_PROJETIL = -10;
    public static final int LARGURA_NAVE = TILE_SIZE * 2;
    public static final int ALTURA_NAVE = TILE_SIZE;
    public static final int LARGURA_ALIEN = TILE_SIZE * 2;
    public static final int ALTURA_ALIEN = TILE_SIZE;
} 