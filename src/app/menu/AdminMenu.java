package app.menu;

import app.console.ConsoleInput;
import app.view.Mensagens;
import model.item.Item;
import services.RestauranteService;

public class AdminMenu {
    private final RestauranteService restauranteService;
    private final ConsoleInput input;

    public AdminMenu(RestauranteService restauranteService, ConsoleInput input) {
        this.restauranteService = restauranteService;
        this.input = input;
    }

    public void executar() {
        int opcao;
        do {
            opcao = input.lerInteiro(Mensagens.menuAdmin(restauranteService.getAdministrador().getNome()));

            switch (opcao) {
                case 1:
                    cadastrarItem();
                    break;
                case 2:
                    if (restauranteService.getCardapio().estaVazio()) {
                        System.out.println(Mensagens.CARDAPIO_VAZIO);
                    } else {
                        restauranteService.getCardapio().visualizarItens();
                    }
                    break;
                case 3:
                    if (restauranteService.getCardapio().estaVazio()) {
                        System.out.println(Mensagens.CARDAPIO_VAZIO);
                    } else {
                        exibirDetalhesItem();
                    }
                    break;
                case 4:
                    restauranteService.getAdministrador().informacoesUsuario();
                    break;
                case 5:
                    break;
                default:
                    System.out.println(Mensagens.OPCAO_INVALIDA);
            }
        } while (opcao != 5);
    }

    private void cadastrarItem() {
        int opcao = input.lerInteiro(Mensagens.menuTipoCadastro());

        switch (opcao) {
            case 1: {
                String nomeItem = input.lerTextoObrigatorio("\nPRATO PRINCIPAL\nDigite o nome do item: ");
                double precoItem = input.lerDouble("Digite o preco do item (R$): ");
                int quantidadeItem = input.lerInteiro("Digite a quantidade de itens: ");
                String tipoItem = input.lerTextoObrigatorio("Digite o tipo de prato principal: ");
                String acompanhamentos = input.lerTextoObrigatorio("Digite os acompanhamentos: ");

                restauranteService.cadastrarPratoPrincipal(nomeItem, precoItem, quantidadeItem, tipoItem, acompanhamentos);
                System.out.println(Mensagens.ITEM_CADASTRADO_SUCESSO);
                break;
            }
            case 2: {
                String nomeItem = input.lerTextoObrigatorio("\nENTRADA\nDigite o nome do item: ");
                double precoItem = input.lerDouble("Digite o preco do item (R$): ");
                int quantidadeItem = input.lerInteiro("Digite a quantidade de itens: ");
                String tipoItem = input.lerTextoObrigatorio("Digite o tipo de entrada: ");
                String tamanho = input.lerTextoObrigatorio("Digite o tamanho da entrada: ");

                restauranteService.cadastrarEntrada(nomeItem, precoItem, quantidadeItem, tipoItem, tamanho);
                System.out.println(Mensagens.ITEM_CADASTRADO_SUCESSO);
                break;
            }
            case 3: {
                String nomeItem = input.lerTextoObrigatorio("\nBEBIDA\nDigite o nome do item: ");
                double precoItem = input.lerDouble("Digite o preco do item (R$): ");
                int quantidadeItem = input.lerInteiro("Digite a quantidade de itens: ");
                String teorAlcoolico = input.lerTextoObrigatorio("Digite o teor alcoolico da bebida: ");
                String volume = input.lerTextoObrigatorio("Digite o volume da bebida: ");

                restauranteService.cadastrarBebida(nomeItem, precoItem, quantidadeItem, teorAlcoolico, volume);
                System.out.println(Mensagens.ITEM_CADASTRADO_SUCESSO);
                break;
            }
            case 4: {
                String nomeItem = input.lerTextoObrigatorio("\nSOBREMESA\nDigite o nome do item: ");
                double precoItem = input.lerDouble("Digite o preco do item (R$): ");
                int quantidadeItem = input.lerInteiro("Digite a quantidade de itens: ");
                String tipoItem = input.lerTextoObrigatorio("Digite o tipo da sobremesa: ");

                restauranteService.cadastrarSobremesa(nomeItem, precoItem, quantidadeItem, tipoItem);
                System.out.println(Mensagens.ITEM_CADASTRADO_SUCESSO);
                break;
            }
            default:
                System.out.println(Mensagens.OPCAO_INVALIDA);
        }
    }

    private void exibirDetalhesItem() {
        int codigoItem = input.lerInteiro(Mensagens.promptCodigoItem());
        Item item = restauranteService.buscarItem(codigoItem).orElse(null);

        if (item == null) {
            System.out.println(Mensagens.ITEM_NAO_ENCONTRADO);
            return;
        }

        System.out.println(item.descricaoProduto());
    }
}
