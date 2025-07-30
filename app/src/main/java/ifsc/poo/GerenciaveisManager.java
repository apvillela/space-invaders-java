package ifsc.poo;

import java.awt.Graphics;
import java.util.List;

public interface GerenciaveisManager<T extends Entidade> {
    
    void adicionarEntidade(T entidade);
    
    void removerEntidade(T entidade);
    
    void limpar();
    
    List<T> getEntidades();
    
    int getQuantidadeEntidades();
    
    void renderizar(Graphics g);
    
    boolean atualizar();
} 