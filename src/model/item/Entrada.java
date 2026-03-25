package model.item;

import java.util.ArrayList;
import java.util.List;

public class Entrada extends Item {
    private final String tipo;
    private final String tamanho;

    public Entrada(int codigo, String nome, double preco, int quantidade, String tipo, String tamanho) {
        super(codigo, nome, preco, quantidade);
        this.tipo = tipo;
        this.tamanho = tamanho;
    }

    @Override
    protected String getCategoria() {
        return "ENTRADA";
    }

    @Override
    protected List<String> getDetalhesEspecificos() {
        List<String> detalhes = new ArrayList<>();
        detalhes.add("Tipo: " + tipo);
        detalhes.add("Tamanho: " + tamanho);
        return detalhes;
    }
}
