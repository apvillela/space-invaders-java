package ifsc.poo;

import java.awt.Graphics;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

public abstract class EntidadeManager<T extends Entidade> implements GerenciaveisManager<T> {
    protected final List<T> entidades;
    protected final int larguraTela;
    protected final int alturaTela;

    public EntidadeManager(int larguraTela, int alturaTela) {
        if (larguraTela <= 0 || alturaTela <= 0) {
            throw new IllegalArgumentException("Dimensões da tela devem ser positivas");
        }
        this.entidades = new ArrayList<>();
        this.larguraTela = larguraTela;
        this.alturaTela = alturaTela;
    }

    @Override
    public void adicionarEntidade(T entidade) {
        if (entidade != null) {
            entidades.add(entidade);
        }
    }

    @Override
    public void removerEntidade(T entidade) {
        entidades.remove(entidade);
    }

    @Override
    public void limpar() {
        entidades.clear();
    }

    @Override
    public List<T> getEntidades() {
        return Collections.unmodifiableList(entidades);
    }

    @Override
    public int getQuantidadeEntidades() {
        return entidades.size();
    }

    public long contarEntidades(Predicate<T> filtro) {
        if (filtro == null) {
            throw new IllegalArgumentException("Filtro não pode ser null");
        }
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

    public void removerSe(Predicate<T> condicao) {
        if (condicao != null) {
            entidades.removeIf(condicao);
        }
    }

    protected List<T> getEntidadesInternas() {
        return entidades;
    }

    public int getLarguraTela() {
        return larguraTela;
    }

    public int getAlturaTela() {
        return alturaTela;
    }
} 