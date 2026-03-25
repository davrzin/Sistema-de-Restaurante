package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import model.item.Bebida;
import model.item.Entrada;
import model.item.Item;
import model.item.PratoPrincipal;
import model.item.Sobremesa;

public class Cardapio {
    private final List<Item> itens;

    public Cardapio() {
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("Item nao pode ser nulo.");
        }
        itens.add(item);
    }

    public boolean estaVazio() {
        return itens.isEmpty();
    }

    public List<Item> getItens() {
        return Collections.unmodifiableList(itens);
    }

    public Optional<Item> buscarItem(int codigo) {
        for (Item item : itens) {
            if (item.getCodigo() == codigo) {
                return Optional.of(item);
            }
        }
        return Optional.empty();
    }

    public boolean descontarEstoque(int codigo) {
        Optional<Item> itemOpt = buscarItem(codigo);
        if (!itemOpt.isPresent()) {
            return false;
        }

        Item item = itemOpt.get();
        return item.reduzirEstoque(1);
    }

    public void devolverAoEstoque(int codigo, int quantidade) {
        if (quantidade <= 0) {
            return;
        }

        for (Item item : itens) {
            if (item.getCodigo() == codigo) {
                item.aumentarEstoque(quantidade);
                return;
            }
        }
    }

    public void visualizarItens() {
        if (itens.isEmpty()) {
            System.out.println("CARDAPIO VAZIO !");
            return;
        }

        System.out.println("\n-- CARDAPIO -- \n");
        exibirCategoria("PRATOS PRINCIPAIS", PratoPrincipal.class);
        exibirCategoria("ENTRADAS", Entrada.class);
        exibirCategoria("BEBIDAS", Bebida.class);
        exibirCategoria("SOBREMESAS", Sobremesa.class);
    }

    private void exibirCategoria(String titulo, Class<?> categoria) {
        System.out.println("~ " + titulo + " ~");
        boolean possuiItens = false;

        for (Item item : itens) {
            if (categoria.isInstance(item)) {
                possuiItens = true;
                System.out.println("   " + item.resumoLinha());
            }
        }

        if (!possuiItens) {
            System.out.println("   Sem itens cadastrados.");
        }

        System.out.println();
    }
}
