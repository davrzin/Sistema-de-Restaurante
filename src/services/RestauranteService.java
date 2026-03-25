package services;

import java.util.Optional;

import model.Admin;
import model.Cardapio;
import model.Carrinho;
import model.Usuario;
import model.item.Bebida;
import model.item.Entrada;
import model.item.Item;
import model.item.PratoPrincipal;
import model.item.Sobremesa;

public class RestauranteService {
    private int proximoCodigo = 1;
    private final Cardapio cardapio;
    private final Admin administrador;
    private final Usuario cliente;

    public RestauranteService(String nomeRestaurante, String nomeCliente) {
        this.cardapio = new Cardapio();
        this.administrador = new Admin(nomeRestaurante);
        this.cliente = new Usuario(nomeCliente);
    }

    public Cardapio getCardapio() {
        return cardapio;
    }

    public Admin getAdministrador() {
        return administrador;
    }

    public Usuario getCliente() {
        return cliente;
    }

    public Carrinho criarCarrinho() {
        return new Carrinho();
    }

    public void cadastrarPratoPrincipal(String nome, double preco, int quantidade, String tipo, String acompanhamentos) {
        Item item = new PratoPrincipal(gerarCodigo(), nome, preco, quantidade, tipo, acompanhamentos);
        cardapio.adicionarItem(item);
    }

    public void cadastrarEntrada(String nome, double preco, int quantidade, String tipo, String tamanho) {
        Item item = new Entrada(gerarCodigo(), nome, preco, quantidade, tipo, tamanho);
        cardapio.adicionarItem(item);
    }

    public void cadastrarBebida(String nome, double preco, int quantidade, String teorAlcoolico, String volume) {
        Item item = new Bebida(gerarCodigo(), nome, preco, quantidade, teorAlcoolico, volume);
        cardapio.adicionarItem(item);
    }

    public void cadastrarSobremesa(String nome, double preco, int quantidade, String tipo) {
        Item item = new Sobremesa(gerarCodigo(), nome, preco, quantidade, tipo);
        cardapio.adicionarItem(item);
    }

    public Optional<Item> buscarItem(int codigo) {
        return cardapio.buscarItem(codigo);
    }

    public boolean adicionarItemAoCarrinho(int codigo, Carrinho carrinho) {
        Optional<Item> itemOpt = cardapio.buscarItem(codigo);
        if (!itemOpt.isPresent()) {
            return false;
        }

        Item item = itemOpt.get();
        if (!cardapio.descontarEstoque(codigo)) {
            return false;
        }

        carrinho.adicionarItem(item);
        return true;
    }

    public double finalizarCompra(Carrinho carrinho) {
        double total = carrinho.finalizarCompra();
        administrador.creditarSaldo(total);
        return total;
    }

    private int gerarCodigo() {
        return proximoCodigo++;
    }
}
