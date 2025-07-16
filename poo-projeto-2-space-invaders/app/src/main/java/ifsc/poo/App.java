package ifsc.poo;



import javax.swing.*;

public class App {
    public static void main(String[] args) {
        boolean modoCoop = false;

        if (args.length > 0 && args[0].equalsIgnoreCase("coop")) {
            modoCoop = true;
        }

        int largura = 32 * 16;
        int altura = 32 * 16;

        JFrame janela = new JFrame("Space Invaders - IFSC");
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setResizable(false);

        MotorDoJogo motor = new MotorDoJogo(modoCoop);
        janela.add(motor);
        janela.pack();
        janela.setSize(largura, altura);
        janela.setLocationRelativeTo(null);
        janela.setVisible(true);

        motor.requestFocus();
    }
}
//falta testar