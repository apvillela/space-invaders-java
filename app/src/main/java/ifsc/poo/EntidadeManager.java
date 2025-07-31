package ifsc.poo;

import java.awt.Graphics;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public abstract class EntidadeManager<T extends Entidade> implements Renderable {
    protected final List<T> entidades;
    protected final int larguraTela;
    protected final int alturaTela;

    public EntidadeManager(int larguraTela, int alturaTela) {
        this.entidades = new ArrayList<>();
        this.larguraTela = larguraTela;
        this.alturaTela = alturaTela;
    }

    public void adicionarEntidade(T entidade) {
        if (entidade != null) {
            entidades.add(entidade);
        }
    }

    public void limpar() {
        entidades.clear();
    }

    public long contarEntidades(Predicate<T> filtro) {
        return entidades.stream().filter(filtro).count();
    }

    @Override
    public void renderizar(Graphics g) {
        for (T entidade : entidades) {
            if (entidade != null) {
                entidade.renderizar(g);
            }
        }
    }

    protected List<T> getEntidadesInternas() {
        return entidades;
    }

    public abstract boolean atualizar();
} 