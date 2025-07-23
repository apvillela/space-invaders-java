package ifsc.poo;

import javax.swing.JFrame;

public class GameLauncher {
    
    public void iniciarJogo(String[] args) {
        boolean modoCoop = processarArgumentos(args);
        criarEConfigurarJanela(modoCoop);
    }
    
    private boolean processarArgumentos(String[] args) {
        return args.length > 0 && args[0].equalsIgnoreCase("coop");
    }
    
    private void criarEConfigurarJanela(boolean modoCoop) {
        JFrame janela = new JFrame("Space Invaders - IFSC");
        configurarJanela(janela);
        
        MotorDoJogo motor = new MotorDoJogo(modoCoop);
        janela.add(motor);
        
        finalizarConfiguracao(janela, motor);
    }
    
    private void configurarJanela(JFrame janela) {
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setResizable(false);
        janela.setSize(GameConfig.LARGURA_TELA, GameConfig.ALTURA_TELA);
        janela.setLocationRelativeTo(null);
    }
    
    private void finalizarConfiguracao(JFrame janela, MotorDoJogo motor) {
        janela.pack();
        janela.setVisible(true);
        motor.requestFocus();
    }
} 