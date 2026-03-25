package model.item;

import java.util.ArrayList;
import java.util.List;

public abstract class Item {
    private final int codigo;
    private final String nome;
    private final double preco;
    private int quantidade;

    public Item(int codigo, String nome, double preco, int quantidade) {
        if (codigo <= 0) {
            throw new IllegalArgumentException("Codigo deve ser maior que zero.");
        }
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do item nao pode ser vazio.");
        }
        if (preco < 0) {
            throw new IllegalArgumentException("Preco nao pode ser negativo.");
        }
        if (quantidade < 0) {
            throw new IllegalArgumentException("Quantidade nao pode ser negativa.");
        }

        this.codigo = codigo;
        this.nome = nome.trim();
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public boolean reduzirEstoque(int unidades) {
        if (unidades <= 0) {
            return false;
        }
        if (quantidade < unidades) {
            return false;
        }
        quantidade -= unidades;
        return true;
    }

    public void aumentarEstoque(int unidades) {
        if (unidades <= 0) {
            return;
        }
        quantidade += unidades;
    }

    public String resumoLinha() {
        return String.format("Cod. %d - %s: R$ %.2f (%d em estoque)", codigo, nome, preco, quantidade);
    }

    public String descricaoProduto() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n~~ ").append(getCategoria()).append(" ~~\n\n");
        sb.append("------------ ").append(nome).append(" ------------\n\n");
        sb.append("  - Codigo: ").append(codigo).append("\n");
        sb.append(String.format("  - Preco: R$ %.2f\n", preco));

        List<String> detalhes = new ArrayList<>(getDetalhesEspecificos());
        for (String detalhe : detalhes) {
            sb.append("  - ").append(detalhe).append("\n");
        }

        sb.append("  - Quantidade: ").append(quantidade).append("\n");
        return sb.toString();
    }

    protected abstract String getCategoria();

    protected abstract List<String> getDetalhesEspecificos();
}
