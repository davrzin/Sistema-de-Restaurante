package tests;

import model.Carrinho;
import model.item.Item;
import services.RestauranteService;

public class RestauranteServiceTest {
    public void deveCadastrarItensComCodigoSequencial() {
        RestauranteService service = new RestauranteService("Restaurante", "Cliente");

        service.cadastrarPratoPrincipal("Picanha", 45.0, 10, "Carne", "Arroz");
        service.cadastrarSobremesa("Pudim", 12.0, 5, "Doce");

        Item primeiro = service.buscarItem(1).orElseThrow(() -> new AssertionError("Item 1 ausente"));
        Item segundo = service.buscarItem(2).orElseThrow(() -> new AssertionError("Item 2 ausente"));

        AssertUtils.equalsInt("Codigo do primeiro item", 1, primeiro.getCodigo());
        AssertUtils.equalsInt("Codigo do segundo item", 2, segundo.getCodigo());
    }

    public void deveDescontarEstoqueAoAdicionarNoCarrinho() {
        RestauranteService service = new RestauranteService("Restaurante", "Cliente");
        service.cadastrarBebida("Suco", 8.5, 2, "0%", "300ml");

        Carrinho carrinho = service.criarCarrinho();

        boolean primeiraAdicao = service.adicionarItemAoCarrinho(1, carrinho);
        boolean segundaAdicao = service.adicionarItemAoCarrinho(1, carrinho);
        boolean terceiraAdicao = service.adicionarItemAoCarrinho(1, carrinho);

        Item item = service.buscarItem(1).orElseThrow(() -> new AssertionError("Item ausente"));

        AssertUtils.isTrue("Primeira adicao deveria funcionar", primeiraAdicao);
        AssertUtils.isTrue("Segunda adicao deveria funcionar", segundaAdicao);
        AssertUtils.isFalse("Terceira adicao deveria falhar por falta de estoque", terceiraAdicao);
        AssertUtils.equalsInt("Estoque deve chegar a zero", 0, item.getQuantidade());
        AssertUtils.equalsDouble("Subtotal do carrinho", 17.0, carrinho.calcularSubtotal(), 0.0001);
    }

    public void deveCreditarSaldoAoFinalizarCompra() {
        RestauranteService service = new RestauranteService("Restaurante", "Cliente");
        service.cadastrarEntrada("Bruschetta", 15.0, 3, "Veg", "Media");

        Carrinho carrinho = service.criarCarrinho();
        service.adicionarItemAoCarrinho(1, carrinho);
        service.adicionarItemAoCarrinho(1, carrinho);

        double total = service.finalizarCompra(carrinho);

        AssertUtils.equalsDouble("Total da compra", 30.0, total, 0.0001);
        AssertUtils.equalsDouble("Saldo do admin", 30.0, service.getAdministrador().getSaldo(), 0.0001);
        AssertUtils.isTrue("Carrinho deve estar vazio apos finalizar", carrinho.estaVazio());
    }
}
