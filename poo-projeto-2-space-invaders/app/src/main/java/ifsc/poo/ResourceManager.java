package ifsc.poo;

import javax.swing.ImageIcon;
import java.awt.Image;
import java.util.HashMap;
import java.util.Map;

public class ResourceManager {
    private static ResourceManager instance;
    private final Map<String, Image> imagensCarregadas;
    private final Map<CorEVidaAliens, Image> alienImagens;

    private ResourceManager() {
        imagensCarregadas = new HashMap<>();
        alienImagens = new HashMap<>();
        carregarImagens();
    }

    public static ResourceManager getInstance() {
        if (instance == null) {
            instance = new ResourceManager();
        }
        return instance;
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
} 