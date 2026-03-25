package model.item;

import java.util.ArrayList;
import java.util.List;

public class Bebida extends Item {
    private final String teorAlcoolico;
    private final String volume;

    public Bebida(int codigo, String nome, double preco, int quantidade, String teorAlcoolico, String volume) {
        super(codigo, nome, preco, quantidade);
        this.teorAlcoolico = teorAlcoolico;
        this.volume = volume;
    }

    @Override
    protected String getCategoria() {
        return "BEBIDA";
    }

    @Override
    protected List<String> getDetalhesEspecificos() {
        List<String> detalhes = new ArrayList<>();
        detalhes.add("Teor alcoolico: " + teorAlcoolico);
        detalhes.add("Volume: " + volume);
        return detalhes;
    }
}
