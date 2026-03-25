package app.menu;

import app.console.ConsoleInput;
import app.view.Mensagens;
import model.Carrinho;
import model.item.Item;
import services.RestauranteService;

public class UsuarioMenu {
    private final RestauranteService restauranteService;
    private final ConsoleInput input;

    public UsuarioMenu(RestauranteService restauranteService, ConsoleInput input) {
        this.restauranteService = restauranteService;
        this.input = input;
    }

    public void executar() {
        Carrinho carrinho = restauranteService.criarCarrinho();
        int opcao;

        do {
            opcao = input.lerInteiro(Mensagens.menuUsuario(restauranteService.getCliente().getNome()));

            switch (opcao) {
                case 1:
                    if (restauranteService.getCardapio().estaVazio()) {
                        System.out.println(Mensagens.CARDAPIO_VAZIO_USUARIO);
                    } else {
                        menuCardapioUsuario(carrinho);
                    }
                    break;
                case 2:
                    if (carrinho.estaVazio()) {
                        System.out.println(Mensagens.CARRINHO_VAZIO);
                    } else {
                        carrinho.visualizarItens();
                    }
                    break;
                case 3:
                    finalizarCompra(carrinho);
                    break;
                case 4:
                    break;
                default:
                    System.out.println(Mensagens.OPCAO_INVALIDA);
            }
        } while (opcao != 4);

        if (!carrinho.estaVazio()) {
            carrinho.devolverItensAoCardapio(restauranteService.getCardapio());
            System.out.println(Mensagens.ITENS_DEVOLVIDOS_ESTOQUE);
        }
    }

    private void menuCardapioUsuario(Carrinho carrinho) {
        restauranteService.getCardapio().visualizarItens();

        int opcao = input.lerInteiro(Mensagens.menuCardapioUsuario());

        switch (opcao) {
            case 1:
                Item itemDesejado = exibirDetalhesItem();
                if (itemDesejado != null) {
                    adicionarItemCarrinho(itemDesejado, carrinho);
                }
                break;
            case 2:
                break;
            default:
                System.out.println(Mensagens.OPCAO_INVALIDA);
        }
    }

    private Item exibirDetalhesItem() {
        int codigoItem = input.lerInteiro(Mensagens.promptCodigoItem());
        Item item = restauranteService.buscarItem(codigoItem).orElse(null);

        if (item == null) {
            System.out.println(Mensagens.ITEM_NAO_ENCONTRADO);
            return null;
        }

        System.out.println(item.descricaoProduto());
        return item;
    }

    private void adicionarItemCarrinho(Item item, Carrinho carrinho) {
        int opcao = input.lerInteiro(Mensagens.promptConfirmarAdicionarCarrinho());

        if (opcao == 1) {
            if (item.getQuantidade() == 0) {
                System.out.println(Mensagens.ITEM_SEM_ESTOQUE);
                return;
            }
            if (restauranteService.adicionarItemAoCarrinho(item.getCodigo(), carrinho)) {
                System.out.print(Mensagens.itemAdicionadoSucesso(item.getNome()));
            } else {
                System.out.println(Mensagens.ESTOQUE_INSUFICIENTE);
            }
        } else if (opcao != 2) {
            System.out.println(Mensagens.OPCAO_INVALIDA);
        }
    }

    private void finalizarCompra(Carrinho carrinho) {
        double valorTotal = carrinho.calcularSubtotal();
        if (valorTotal <= 0) {
            System.out.println(Mensagens.NENHUM_ITEM_CARRINHO);
            return;
        }

        restauranteService.finalizarCompra(carrinho);
        System.out.print(Mensagens.pedidoFinalizado(valorTotal));
    }
}
