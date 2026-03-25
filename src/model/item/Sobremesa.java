package model.item;

import java.util.ArrayList;
import java.util.List;

public class Sobremesa extends Item {
    private final String tipo;

    public Sobremesa(int codigo, String nome, double preco, int quantidade, String tipo) {
        super(codigo, nome, preco, quantidade);
        this.tipo = tipo;
    }

    @Override
    protected String getCategoria() {
        return "SOBREMESA";
    }

    @Override
    protected List<String> getDetalhesEspecificos() {
        List<String> detalhes = new ArrayList<>();
        detalhes.add("Tipo: " + tipo);
        return detalhes;
    }
}
