package model.item;

import java.util.ArrayList;
import java.util.List;

public class PratoPrincipal extends Item {
    private final String tipo;
    private final String acompanhamentos;

    public PratoPrincipal(int codigo, String nome, double preco, int quantidade, String tipo, String acompanhamentos) {
        super(codigo, nome, preco, quantidade);
        this.tipo = tipo;
        this.acompanhamentos = acompanhamentos;
    }

    @Override
    protected String getCategoria() {
        return "PRATO PRINCIPAL";
    }

    @Override
    protected List<String> getDetalhesEspecificos() {
        List<String> detalhes = new ArrayList<>();
        detalhes.add("Tipo: " + tipo);
        detalhes.add("Acompanhamentos: " + acompanhamentos);
        return detalhes;
    }
}
