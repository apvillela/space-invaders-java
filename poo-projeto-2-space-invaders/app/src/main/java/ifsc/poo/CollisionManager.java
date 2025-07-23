package ifsc.poo;

import java.util.List;

public class CollisionManager {
    
    public static boolean verificarColisao(Entidade entidade1, Entidade entidade2) {
        return entidade1.getX() < entidade2.getX() + entidade2.getLargura() &&
               entidade1.getX() + entidade1.getLargura() > entidade2.getX() &&
               entidade1.getY() < entidade2.getY() + entidade2.getAltura() &&
               entidade1.getY() + entidade1.getAltura() > entidade2.getY();
    }

    public static int processarColisaoProjetilAlien(List<Projetil> projeteis, List<Alien> aliens) {
        int pontos = 0;
        for (Projetil proj : projeteis) {
            if (!proj.isUsado()) {
                for (Alien alien : aliens) {
                    if (alien.estaVivo() && verificarColisao(proj, alien)) {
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
} 