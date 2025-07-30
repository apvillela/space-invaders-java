package ifsc.poo;

import java.awt.event.KeyEvent;

public class InputManager {
    private final Jogador jogador1;
    private final Jogador jogador2;
    private final boolean modoCoop;

    public InputManager(Jogador jogador1, Jogador jogador2, boolean modoCoop) {
        this.jogador1 = jogador1;
        this.jogador2 = jogador2;
        this.modoCoop = modoCoop;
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
} 