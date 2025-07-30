package ifsc.poo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class MotorDoJogo extends JPanel implements ActionListener, KeyListener {

    private final Jogador jogador1;
    private Jogador jogador2 = null;

    private final GerenciadorDeAliens gerenciador;
    private final GerenciadorDeFases gerenciadorFases;
    private final Timer loop;

    private final boolean modoCoop;

    private int pontuacao;
    private boolean gameOver;
    private boolean pausado;

    private final Map<String, Image> imagensCarregadas;
    private final Map<CorEVidaAliens, Image> alienImagens;

    public MotorDoJogo(boolean coop) {
        setPreferredSize(new Dimension(GameConfig.LARGURA_TELA, GameConfig.ALTURA_TELA));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        this.modoCoop = coop;
        
        this.pontuacao = 0;
        this.gameOver = false;
        this.pausado = false;

        this.imagensCarregadas = new HashMap<>();
        this.alienImagens = new HashMap<>();
        carregarImagens();

        jogador1 = new Jogador(
                GameConfig.LARGURA_TELA / 4 - GameConfig.TILE_SIZE,
                GameConfig.ALTURA_TELA - GameConfig.TILE_SIZE * 2,
                GameConfig.LARGURA_NAVE, GameConfig.ALTURA_NAVE,
                GameConfig.VELOCIDADE_JOGADOR, 
                getImagemNave1(),
                0, modoCoop ? GameConfig.LARGURA_TELA / 2 : GameConfig.LARGURA_TELA, 1
        );

        if (modoCoop) {
            jogador2 = new Jogador(
                    GameConfig.LARGURA_TELA * 3 / 4 - GameConfig.TILE_SIZE,
                    GameConfig.ALTURA_TELA - GameConfig.TILE_SIZE * 2,
                    GameConfig.LARGURA_NAVE, GameConfig.ALTURA_NAVE,
                    GameConfig.VELOCIDADE_JOGADOR, 
                    getImagemNave2(),
                    GameConfig.LARGURA_TELA / 2, GameConfig.LARGURA_TELA, 2
            );
        }

        gerenciador = new GerenciadorDeAliens(GameConfig.LARGURA_TELA, GameConfig.ALTURA_TELA);
        gerenciadorFases = new GerenciadorDeFases(GameConfig.TILE_SIZE, getAlienImagens());
        adicionarAliensNaFase();

        loop = new Timer(1000 / GameConfig.FPS, this);
        loop.start();
    }

    private void carregarImagens() {
        imagensCarregadas.put("ship1", carregarImagem("ship1.png"));
        imagensCarregadas.put("ship2", carregarImagem("ship2.png"));
        
        for (CorEVidaAliens tipo : CorEVidaAliens.values()) {
            Image img = carregarImagem(tipo.getNomeSprite());
            alienImagens.put(tipo, img);
        }
    }

    private Image carregarImagem(String nome) {
        return new ImageIcon(getClass().getClassLoader().getResource(nome)).getImage();
    }

    public Image getImagemNave1() {
        return imagensCarregadas.get("ship1");
    }

    public Image getImagemNave2() {
        return imagensCarregadas.get("ship2");
    }

    public Map<CorEVidaAliens, Image> getAlienImagens() {
        return alienImagens;
    }

    public Image getImagemAlien(CorEVidaAliens tipo) {
        return alienImagens.get(tipo);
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

    public void processarInput(int keyCode) {
        switch (keyCode) {
            case KeyEvent.VK_A -> jogador1.moverEsquerda();
            case KeyEvent.VK_D -> jogador1.moverDireita();
            case KeyEvent.VK_SPACE -> jogador1.atirar(
                GameConfig.LARGURA_PROJETIL, 
                GameConfig.ALTURA_PROJETIL, 
                GameConfig.VELOCIDADE_PROJETIL
            );
            case KeyEvent.VK_J -> {
                if (modoCoop && jogador2 != null) jogador2.moverEsquerda();
            }
            case KeyEvent.VK_L -> {
                if (modoCoop && jogador2 != null) jogador2.moverDireita();
            }
            case KeyEvent.VK_K -> {
                if (modoCoop && jogador2 != null)
                    jogador2.atirar(
                        GameConfig.LARGURA_PROJETIL, 
                        GameConfig.ALTURA_PROJETIL, 
                        GameConfig.VELOCIDADE_PROJETIL
                    );
            }
        }
    }

    private void adicionarAliensNaFase() {
        try {
            List<Alien> aliens = gerenciadorFases.criarAliensParaFase();
            for (Alien alien : aliens) {
                gerenciador.adicionarAlien(alien);
            }
        } catch (Exception e) {
            System.err.println("Erro ao carregar fase kkkkk: " + e.getMessage());
        }
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        jogador1.renderizar(g);
        if (modoCoop && jogador2 != null) {
            jogador2.renderizar(g);
        }

        gerenciador.renderizar(g);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        if (isGameOver()) {
            g.drawString("Fim de Jogo! Pontuação: " + getPontuacao(), 10, 30);
        } else {
            g.drawString("Pontuação: " + getPontuacao(), 10, 30);
            g.drawString("Fase: " + gerenciadorFases.getFaseAtual(), 10, 60);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (isJogando()) {
            jogador1.atualizarProjeteis(GameConfig.ALTURA_TELA);
            if (modoCoop && jogador2 != null) {
                jogador2.atualizarProjeteis(GameConfig.ALTURA_TELA);
            }

            boolean alienChegouAoJogador = gerenciador.atualizar(jogador1.getY());
            if (alienChegouAoJogador) {
                terminarJogo();
            }

            int pontos1 = gerenciador.verificarColisoes(jogador1.getProjeiteisParaColisao());
            int pontos2 = modoCoop ? gerenciador.verificarColisoes(jogador2.getProjeiteisParaColisao()) : 0;

            adicionarPontos(pontos1 + pontos2);

            if (gerenciador.todosMortos()) {
                gerenciador.limpar();
                gerenciadorFases.proximaFase();
                adicionarAliensNaFase();
            }

            repaint();
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {}

    @Override
    public void keyReleased(KeyEvent e) {
        if (isGameOver()) return;
        processarInput(e.getKeyCode());
    }

    @Override
    public void keyTyped(KeyEvent e) {}
}
