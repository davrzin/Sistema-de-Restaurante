package app;

import java.util.Scanner;

import app.console.ConsoleInput;
import app.menu.AdminMenu;
import app.menu.UsuarioMenu;
import app.view.Mensagens;
import services.RestauranteService;
import util.LimparTerminal;

public class Main {
    private static final Scanner SC = new Scanner(System.in);
    private static final ConsoleInput INPUT = new ConsoleInput(SC);
    private static final RestauranteService RESTAURANTE_SERVICE = new RestauranteService("Chico na Brasa", "Usuario");
    private static final AdminMenu ADMIN_MENU = new AdminMenu(RESTAURANTE_SERVICE, INPUT);
    private static final UsuarioMenu USUARIO_MENU = new UsuarioMenu(RESTAURANTE_SERVICE, INPUT);

    public static void main(String[] args) {
        int opcaoLogin;
        do {
            opcaoLogin = INPUT.lerInteiro(Mensagens.menuLogin());

            switch (opcaoLogin) {
                case 1:
                    ADMIN_MENU.executar();
                    break;
                case 2:
                    USUARIO_MENU.executar();
                    break;
                case 3:
                    LimparTerminal.limpar();
                    break;
                default:
                    System.out.println(Mensagens.OPCAO_INVALIDA);
            }
        } while (opcaoLogin != 3);

        SC.close();
    }
}
