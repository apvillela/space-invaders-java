package ifsc.poo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class MotorDoJogo extends JPanel implements ActionListener, KeyListener {

    private final Jogador jogador1;
    private Jogador jogador2 = null;

    private final GerenciadorDeAliens gerenciador;
    private final GerenciadorDeFases gerenciadorFases;
    private final GameStateManager gameState;
    private final InputManager inputManager;
    private final ResourceManager resourceManager;
    private final Timer loop;

    private final boolean modoCoop;

    public MotorDoJogo(boolean coop) {
        setPreferredSize(new Dimension(GameConfig.LARGURA_TELA, GameConfig.ALTURA_TELA));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        this.modoCoop = coop;
        this.resourceManager = new ResourceManager();
        this.gameState = new GameStateManager();

        jogador1 = new Jogador(
                GameConfig.LARGURA_TELA / 4 - GameConfig.TILE_SIZE,
                GameConfig.ALTURA_TELA - GameConfig.TILE_SIZE * 2,
                GameConfig.LARGURA_NAVE, GameConfig.ALTURA_NAVE,
                GameConfig.VELOCIDADE_JOGADOR, 
                resourceManager.getImagemNave1(),
                0, modoCoop ? GameConfig.LARGURA_TELA / 2 : GameConfig.LARGURA_TELA, 1
        );

        if (modoCoop) {
            jogador2 = new Jogador(
                    GameConfig.LARGURA_TELA * 3 / 4 - GameConfig.TILE_SIZE,
                    GameConfig.ALTURA_TELA - GameConfig.TILE_SIZE * 2,
                    GameConfig.LARGURA_NAVE, GameConfig.ALTURA_NAVE,
                    GameConfig.VELOCIDADE_JOGADOR, 
                    resourceManager.getImagemNave2(),
                    GameConfig.LARGURA_TELA / 2, GameConfig.LARGURA_TELA, 2
            );
        }

        this.inputManager = new InputManager(jogador1, jogador2, modoCoop);
        gerenciador = new GerenciadorDeAliens(GameConfig.LARGURA_TELA, GameConfig.ALTURA_TELA);
        gerenciadorFases = new GerenciadorDeFases(GameConfig.TILE_SIZE, resourceManager.getAlienImagens());
        adicionarAliensNaFase();

        loop = new Timer(1000 / GameConfig.FPS, this);
        loop.start();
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
        if (gameState.isGameOver()) {
            g.drawString("Fim de Jogo! Pontuação: " + gameState.getPontuacao(), 10, 30);
        } else {
            g.drawString("Pontuação: " + gameState.getPontuacao(), 10, 30);
            g.drawString("Fase: " + gerenciadorFases.getFaseAtual(), 10, 60);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameState.isJogando()) {
            jogador1.atualizarProjeteis(GameConfig.ALTURA_TELA);
            if (modoCoop && jogador2 != null) {
                jogador2.atualizarProjeteis(GameConfig.ALTURA_TELA);
            }

            boolean alienChegouAoJogador = gerenciador.atualizar(jogador1.getY());
            if (alienChegouAoJogador) {
                gameState.terminarJogo();
            }

            int pontos1 = gerenciador.verificarColisoes(jogador1.getProjeiteisParaColisao());
            int pontos2 = modoCoop ? gerenciador.verificarColisoes(jogador2.getProjeiteisParaColisao()) : 0;

            gameState.adicionarPontos(pontos1 + pontos2);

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
        if (gameState.isGameOver()) return;
        inputManager.processarInput(e.getKeyCode());
    }

    @Override
    public void keyTyped(KeyEvent e) {}
}
