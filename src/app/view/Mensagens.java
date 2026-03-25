package app.view;

public final class Mensagens {
    private Mensagens() {
    }

    public static final String OPCAO_INVALIDA = "\nOpcao invalida!";
    public static final String CARDAPIO_VAZIO = "\nCARDAPIO VAZIO !!";
    public static final String CARDAPIO_VAZIO_USUARIO = "\nCARDAPIO VAZIO!!";
    public static final String CARRINHO_VAZIO = "\nCARRINHO VAZIO!!";
    public static final String ITEM_NAO_ENCONTRADO = "O item nao foi encontrado!!";
    public static final String ITEM_CADASTRADO_SUCESSO = "\nItem cadastrado com sucesso!";
    public static final String ITENS_DEVOLVIDOS_ESTOQUE = "\nItens do carrinho foram devolvidos ao estoque.";
    public static final String ITEM_SEM_ESTOQUE = "\nItem sem estoque no momento.";
    public static final String ESTOQUE_INSUFICIENTE = "\nNao foi possivel adicionar o item. Estoque insuficiente.";
    public static final String NENHUM_ITEM_CARRINHO = "\nNenhum item no carrinho !";
    public static final String VALOR_INTEIRO_INVALIDO = "Valor invalido. Digite um numero inteiro.";
    public static final String VALOR_DECIMAL_INVALIDO = "Valor invalido. Digite um numero decimal.";
    public static final String CAMPO_OBRIGATORIO = "Campo obrigatorio. Tente novamente.";

    public static String menuLogin() {
        return "\n~~~~~~~~ Chico na Brasa ~~~~~~~~\n"
                + "       ~~~~~ Login ~~~~~\n\n"
                + "1) Administrador\n"
                + "2) Usuario\n"
                + "3) Sair\n"
                + "Digite um numero: ";
    }

    public static String menuAdmin(String nome) {
        return "\n---------- BEM VINDO, " + nome + "! ----------\n"
                + "1) Cadastrar novo item\n"
                + "2) Visualizar cardapio\n"
                + "3) Visualizar item\n"
                + "4) Ver saldo\n"
                + "5) Sair\n"
                + "Digite um numero: ";
    }

    public static String menuUsuario(String nome) {
        return "\n---------- BEM VINDO, " + nome + "! ----------\n"
                + "1) Visualizar cardapio\n"
                + "2) Visualizar carrinho\n"
                + "3) Finalizar compra\n"
                + "4) Sair\n"
                + "Digite um numero: ";
    }

    public static String menuTipoCadastro() {
        return "\n ------- QUE TIPO DE PRODUTO DESEJA CADASTRAR? -------\n"
                + "1) Prato Principal\n"
                + "2) Entrada\n"
                + "3) Bebida\n"
                + "4) Sobremesa\n"
                + "Digite um numero: ";
    }

    public static String menuCardapioUsuario() {
        return "1) Ver item\n2) Voltar\nDigite um numero: ";
    }

    public static String promptCodigoItem() {
        return "\nDigite o codigo do produto que deseja inspecionar: ";
    }

    public static String promptConfirmarAdicionarCarrinho() {
        return "\nDeseja adicionar esse item no carrinho?\n1) Sim\n2) Nao\nDigite um numero: ";
    }

    public static String itemAdicionadoSucesso(String nomeItem) {
        return String.format("\nItem adicionado com sucesso! (%s)\n", nomeItem);
    }

    public static String pedidoFinalizado(double valorTotal) {
        return String.format("\nPedido finalizado!\nValor total: R$ %.2f\n", valorTotal);
    }
}
