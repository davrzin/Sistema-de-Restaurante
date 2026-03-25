# Sistema de Restaurante

Projeto academico em Java para gestao de cardapio, carrinho e finalizacao de pedidos em console.

## Objetivo

Simular o fluxo basico de um restaurante com dois perfis:

- administrador: cadastra itens e consulta saldo
- usuario: visualiza cardapio, monta carrinho e finaliza compra

## Arquitetura

Organizacao por camadas e responsabilidade:

- app: interface de console e menus
- services: casos de uso e orquestracao de regras
- model: entidades e regras de dominio
- util: apoio tecnico (ex.: limpeza de terminal)
- tests: suite de testes automatizados sem dependencia externa

Estrutura principal:

- src/app/Main.java
- src/app/menu/AdminMenu.java
- src/app/menu/UsuarioMenu.java
- src/app/console/ConsoleInput.java
- src/app/view/Mensagens.java
- src/services/RestauranteService.java
- src/model/Cardapio.java
- src/model/Carrinho.java
- src/model/Admin.java
- src/model/Usuario.java
- src/model/item/Item.java
- src/model/item/PratoPrincipal.java
- src/model/item/Entrada.java
- src/model/item/Bebida.java
- src/model/item/Sobremesa.java
- src/tests/TestRunner.java

## Requisitos

- JDK 17+ (ou versao compativel com seu ambiente)

## Compilar

No diretorio raiz do projeto:

```bash
javac -d bin src\app\Main.java src\app\console\ConsoleInput.java src\app\menu\AdminMenu.java src\app\menu\UsuarioMenu.java src\app\view\Mensagens.java src\services\RestauranteService.java src\util\LimparTerminal.java src\model\*.java src\model\item\*.java src\tests\*.java
```

## Executar aplicacao

```bash
java -cp bin app.Main
```

## Executar testes

```bash
java -cp bin tests.TestRunner
```

## Cobertura da suite de testes

A suite valida regras essenciais:

- cadastro com codigo sequencial
- desconto de estoque ao adicionar item no carrinho
- bloqueio de adicao quando estoque zerar
- calculo de subtotal e finalizacao de compra
- credito de saldo para administrador
- devolucao de itens ao estoque ao sair sem finalizar
- validacao para impedir item nulo no cardapio

## Diferenciais tecnicos

- encapsulamento de entidades
- separacao clara entre UI e regras de negocio
- padronizacao de mensagens de interface
- validacao de entrada para inteiros, decimais e campos obrigatorios
- codigo preparado para extensao de idioma e novas funcionalidades
