package tests;

import model.Cardapio;
import model.Carrinho;
import model.item.Entrada;
import model.item.Item;

public class CardapioECarrinhoTest {
    public void deveDevolverItensDoCarrinhoAoEstoque() {
        Cardapio cardapio = new Cardapio();
        Item item = new Entrada(1, "Batata", 10.0, 4, "Frita", "Media");
        cardapio.adicionarItem(item);

        Carrinho carrinho = new Carrinho();

        cardapio.descontarEstoque(1);
        cardapio.descontarEstoque(1);
        carrinho.adicionarItem(item);
        carrinho.adicionarItem(item);

        AssertUtils.equalsInt("Estoque apos adicao no carrinho", 2, item.getQuantidade());

        carrinho.devolverItensAoCardapio(cardapio);

        AssertUtils.equalsInt("Estoque restaurado apos devolucao", 4, item.getQuantidade());
        AssertUtils.isTrue("Carrinho deve ficar vazio apos devolucao", carrinho.estaVazio());
    }

    public void naoDevePermitirAdicionarItemNuloNoCardapio() {
        Cardapio cardapio = new Cardapio();
        boolean lancou = false;

        try {
            cardapio.adicionarItem(null);
        } catch (IllegalArgumentException e) {
            lancou = true;
        }

        AssertUtils.isTrue("Adicionar item nulo deve lancar IllegalArgumentException", lancou);
    }
}
