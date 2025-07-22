package ifsc.poo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;
import java.util.Map;

public class MotorDoJogo extends JPanel implements ActionListener, KeyListener {

    private final int tileSize = 32;
    private final int colunas = 16;
    private final int linhas = 16;

    private final int larguraTela = tileSize * colunas;
    private final int alturaTela = tileSize * linhas;

    private final Jogador jogador1;
    private Jogador jogador2 = null;

    private final GerenciadorDeAliens gerenciador;
    private final Timer loop;
    private boolean gameOver = false;
    private int pontuacao = 0;

    private final Image nave1Img;
    private final Image nave2Img;
    private final Map<CorEVidaAliens, Image> alienImagens;

    private final boolean modoCoop;

    public MotorDoJogo(boolean coop) {
        setPreferredSize(new Dimension(larguraTela, alturaTela));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        this.modoCoop = coop;

        nave1Img = carregarImagem("ship1.png");
        nave2Img = carregarImagem("ship2.png");
  
        alienImagens = new HashMap<>();
        for (CorEVidaAliens tipo : CorEVidaAliens.values()) {
            alienImagens.put(tipo, carregarImagem(tipo.getNomeSprite()));
        }

        jogador1 = new Jogador(
                larguraTela / 4 - tileSize,
                alturaTela - tileSize * 2,
                tileSize * 2, tileSize,
                tileSize, nave1Img,
                0, larguraTela, 1
        );

        if (modoCoop) {
            jogador2 = new Jogador(
                    larguraTela * 3 / 4 - tileSize,
                    alturaTela - tileSize * 2,
                    tileSize * 2, tileSize,
                    tileSize, nave2Img,
                    larguraTela / 2, larguraTela, 2
            );
        }

        gerenciador = new GerenciadorDeAliens(larguraTela, alturaTela);
        criarAliensSimples();

        loop = new Timer(1000 / 60, this);
        loop.start();
    }

    private Image carregarImagem(String nome) {
        return new ImageIcon(getClass().getClassLoader().getResource(nome)).getImage();
    }

    private void criarAliensSimples() {
        int alienLargura = tileSize * 2;
        int alienAltura = tileSize;
        int inicioX = tileSize;
        int inicioY = tileSize;
        int linhas = 4; 
        int colunas = 4;

        CorEVidaAliens[] tipos = CorEVidaAliens.values();

        for (int i = 0; i < colunas; i++) {
            for (int j = 0; j < linhas; j++) {
                CorEVidaAliens tipo = tipos[j % tipos.length];
                Image sprite = alienImagens.get(tipo);
                
                Alien alien = new Alien(
                        inicioX + i * alienLargura,
                        inicioY + j * alienAltura,
                        alienLargura,
                        alienAltura,
                        tipo, sprite
                );
                gerenciador.adicionarAlien(alien);
            }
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
        if (gameOver) {
            g.drawString("Fim de Jogo! Pontuação: " + pontuacao, 10, 30);
        } else {
            g.drawString("Pontuação: " + pontuacao, 10, 30);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            jogador1.atualizarProjeteis(alturaTela);
            if (modoCoop && jogador2 != null) {
                jogador2.atualizarProjeteis(alturaTela);
            }

            gerenciador.atualizar();

            int pontos1 = gerenciador.verificarColisoes(jogador1.getProjeteis());
            int pontos2 = modoCoop ? gerenciador.verificarColisoes(jogador2.getProjeteis()) : 0;

            pontuacao += pontos1 + pontos2;

            if (gerenciador.todosMortos()) {
                gerenciador.limpar();
                criarAliensSimples(); // depois você substitui por leitura de arquivo
            }

            repaint();
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {}

    @Override
    public void keyReleased(KeyEvent e) {
        if (gameOver) return;

        switch (e.getKeyCode()) {
            // Jogador 1
            case KeyEvent.VK_A -> jogador1.moverEsquerda();
            case KeyEvent.VK_D -> jogador1.moverDireita();
            case KeyEvent.VK_SPACE -> jogador1.atirar(tileSize / 8, tileSize / 2, -10);

            // Jogador 2
            case KeyEvent.VK_LEFT -> {
                if (modoCoop && jogador2 != null) jogador2.moverEsquerda();
            }
            case KeyEvent.VK_RIGHT -> {
                if (modoCoop && jogador2 != null) jogador2.moverDireita();
            }
            case KeyEvent.VK_SHIFT -> {
                if (modoCoop && jogador2 != null)
                    jogador2.atirar(tileSize / 8, tileSize / 2, -10);
            }
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {}
}
