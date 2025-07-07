package ifsc.poo;

import javax.swing.JFrame;

public class App {
    public static void main(String[] args) {
        //window variables
        //Transformar em classe Janela e iniciar uma janela na class Engine
        //Iniciar apenas a engine no App
        int tileSize = 32;
        int rows = 16;
        int columns = 16;
        int boardWidth = tileSize * columns; // 32 * 16 = 512px
        int boardHeight = tileSize * rows; // 32 * 16 = 512px
        
        JFrame frame = new JFrame("Space Invaders");
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //
        SpaceInvadersGame spaceInvaders = new SpaceInvadersGame();
        frame.add(spaceInvaders);
        frame.pack();
        spaceInvaders.requestFocus();
        frame.setVisible(true);
    }
}
