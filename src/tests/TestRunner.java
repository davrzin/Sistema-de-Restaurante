package tests;

public class TestRunner {
    public static void main(String[] args) {
        int total = 0;
        int aprovados = 0;

        RestauranteServiceTest serviceTest = new RestauranteServiceTest();
        CardapioECarrinhoTest dominioTest = new CardapioECarrinhoTest();

        total += 1;
        aprovados += executar("deveCadastrarItensComCodigoSequencial", serviceTest::deveCadastrarItensComCodigoSequencial);

        total += 1;
        aprovados += executar("deveDescontarEstoqueAoAdicionarNoCarrinho", serviceTest::deveDescontarEstoqueAoAdicionarNoCarrinho);

        total += 1;
        aprovados += executar("deveCreditarSaldoAoFinalizarCompra", serviceTest::deveCreditarSaldoAoFinalizarCompra);

        total += 1;
        aprovados += executar("deveDevolverItensDoCarrinhoAoEstoque", dominioTest::deveDevolverItensDoCarrinhoAoEstoque);

        total += 1;
        aprovados += executar("naoDevePermitirAdicionarItemNuloNoCardapio", dominioTest::naoDevePermitirAdicionarItemNuloNoCardapio);

        System.out.println("\nResumo dos testes: " + aprovados + "/" + total + " aprovados");

        if (aprovados != total) {
            System.exit(1);
        }
    }

    private static int executar(String nome, Runnable teste) {
        try {
            teste.run();
            System.out.println("[OK] " + nome);
            return 1;
        } catch (Throwable e) {
            System.out.println("[FALHOU] " + nome + " -> " + e.getMessage());
            return 0;
        }
    }
}
