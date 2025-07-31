package ifsc.poo;

import java.awt.Image;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class GerenciadorDeFases {

    private final int tileSize;
    private final Map<CorEVidaAliens, Image> alienImagens;
    private final Random random;
    private int faseAtual;

    public GerenciadorDeFases(int tileSize, Map<CorEVidaAliens, Image> alienImagens) {
        this.tileSize = tileSize;
        this.alienImagens = alienImagens;
        this.random = new Random();
        this.faseAtual = 1;
    }

    public List<Alien> criarAliensParaFase() throws Exception {
        String nomeArquivo = escolherArranjoParaFase();
        return carregarArranjoDoArquivo(nomeArquivo);
    }

    private String escolherArranjoParaFase() {
        int dificuldade = Math.min(faseAtual, 5);
        int modelo = random.nextInt(4) + 1;
        return "arranjos/dificuldade" + dificuldade + "/dificuldade" + dificuldade + "modelo" + modelo + ".txt";
    }

    private List<Alien> carregarArranjoDoArquivo(String nomeArquivo) throws Exception {
        List<Alien> aliens = new ArrayList<>();
        InputStream is = getClass().getClassLoader().getResourceAsStream(nomeArquivo);
        BufferedReader reader = new BufferedReader(new InputStreamReader(is));
        String linha;
        int y = tileSize;

        while ((linha = reader.readLine()) != null) {
            int x = tileSize;
            for (char c : linha.toCharArray()) {
                CorEVidaAliens tipo = obterTipoAlienPorChar(c);
                if (tipo != null) {
                    Image sprite = alienImagens.get(tipo);
                    Alien alien = new Alien(x, y, tileSize * 2, tileSize, tipo, sprite);
                    aliens.add(alien);
                }
                x += tileSize * 2;
            }
            y += tileSize;
        }
        
        return aliens;
    }

    private CorEVidaAliens obterTipoAlienPorChar(char c) {
        return switch (c) {
            case 'B' -> CorEVidaAliens.BRANCO;
            case 'A' -> CorEVidaAliens.AMARELO;
            case 'Z' -> CorEVidaAliens.AZUL;
            case 'R' -> CorEVidaAliens.ROSA;
            default -> null;
        };
    }


    public void proximaFase() {
        faseAtual++;
    }

    public int getFaseAtual() {
        return faseAtual;
    }
} 