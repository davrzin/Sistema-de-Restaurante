package model;

import java.util.ArrayList;
import java.util.List;

import model.item.Item;

public class Carrinho {
    private final List<ItemCarrinho> itens;

    public Carrinho() {
        this.itens = new ArrayList<>();
    }

    public boolean estaVazio() {
        return itens.isEmpty();
    }

    public void adicionarItem(Item item) {
        for (ItemCarrinho linha : itens) {
            if (linha.codigo == item.getCodigo()) {
                linha.quantidade += 1;
                return;
            }
        }
        itens.add(new ItemCarrinho(item.getCodigo(), item.getNome(), item.getPreco(), 1));
    }

    public void visualizarItens() {
        if (itens.isEmpty()) {
            System.out.println("\nCARRINHO VAZIO !!");
            return;
        }

        System.out.println("\n-- CARRINHO --");
        for (ItemCarrinho linha : itens) {
            System.out.printf("- %s | Qtd: %d | Unit: R$ %.2f | Total: R$ %.2f%n",
                    linha.nome,
                    linha.quantidade,
                    linha.precoUnitario,
                    linha.precoUnitario * linha.quantidade);
        }
        System.out.printf("\nSubtotal: R$ %.2f%n", calcularSubtotal());
    }

    public double calcularSubtotal() {
        double subtotal = 0;
        for (ItemCarrinho linha : itens) {
            subtotal += linha.precoUnitario * linha.quantidade;
        }
        return subtotal;
    }

    public void devolverItensAoCardapio(Cardapio cardapio) {
        for (ItemCarrinho linha : itens) {
            cardapio.devolverAoEstoque(linha.codigo, linha.quantidade);
        }
        itens.clear();
    }

    public double finalizarCompra() {
        double valorDaCompra = calcularSubtotal();
        itens.clear();
        return valorDaCompra;
    }

    private static class ItemCarrinho {
        private final int codigo;
        private final String nome;
        private final double precoUnitario;
        private int quantidade;

        private ItemCarrinho(int codigo, String nome, double precoUnitario, int quantidade) {
            this.codigo = codigo;
            this.nome = nome;
            this.precoUnitario = precoUnitario;
            this.quantidade = quantidade;
        }
    }
}
