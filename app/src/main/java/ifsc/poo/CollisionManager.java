package ifsc.poo;

import java.util.List;

public class CollisionManager {
    
    public static boolean verificarColisao(Entidade entidade1, Entidade entidade2) {
        if (entidade1 == null || entidade2 == null) {
            return false;
        }
        
        return entidade1.getX() < entidade2.getX() + entidade2.getLargura() &&
               entidade1.getX() + entidade1.getLargura() > entidade2.getX() &&
               entidade1.getY() < entidade2.getY() + entidade2.getAltura() &&
               entidade1.getY() + entidade1.getAltura() > entidade2.getY();
    }

    public static int processarColisaoProjetilAlien(List<Projetil> projeteis, List<Alien> aliens) {
        if (projeteis == null || aliens == null) {
            throw new IllegalArgumentException("Listas não podem ser null");
        }
        
        int pontos = 0;
        for (Projetil proj : projeteis) {
            if (proj != null && !proj.isUsado()) {
                for (Alien alien : aliens) {
                    if (alien != null && alien.estaVivo() && verificarColisao(proj, alien)) {
                        proj.marcarComoUsado();
                        alien.receberDano(1);
                        if (!alien.estaVivo()) {
                            pontos += alien.calcularPontos();
                        }
                        break;
                    }
                }
            }
        }
        return pontos;
    }

    public static boolean verificarColisaoJogadorAlien(Jogador jogador, List<Alien> aliens) {
        if (jogador == null || aliens == null) {
            return false;
        }
        
        for (Alien alien : aliens) {
            if (alien != null && alien.estaVivo() && verificarColisao(jogador, alien)) {
                return true;
            }
        }
        return false;
    }
} 