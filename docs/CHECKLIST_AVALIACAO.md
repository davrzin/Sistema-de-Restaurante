# Checklist de Avaliacao - Sistema de Restaurante

Use este checklist para validar criterios de nota maxima antes da entrega/apresentacao.

## 1. Funcionalidades

- [ ] Login com dois perfis (administrador e usuario)
- [ ] Cadastro de todos os tipos de item (prato, entrada, bebida, sobremesa)
- [ ] Visualizacao do cardapio por categorias
- [ ] Visualizacao detalhada de item por codigo
- [ ] Adicao de item ao carrinho com controle de estoque
- [ ] Finalizacao de compra com calculo de total
- [ ] Atualizacao de saldo do administrador
- [ ] Devolucao de itens ao estoque ao sair sem finalizar

## 2. Arquitetura e codigo

- [ ] Camadas separadas (app, services, model, util)
- [ ] Main como orquestrador (sem regra de negocio pesada)
- [ ] Encapsulamento das entidades
- [ ] Regras de negocio centralizadas no service e dominio
- [ ] Nomes e responsabilidades claros nas classes

## 3. Qualidade e robustez

- [ ] Validacao de entrada de usuario (inteiro, decimal, texto obrigatorio)
- [ ] Tratamento de cenarios de erro (item nao encontrado, estoque insuficiente)
- [ ] Mensagens centralizadas para manutencao
- [ ] Sem erros de compilacao
- [ ] Fluxo testado manualmente ponta a ponta

## 4. Testes automatizados

- [ ] TestRunner executa sem falhas
- [ ] Cobertura das regras criticas de negocio
- [ ] Testes documentados no README

## 5. Apresentacao

- [ ] Explicar arquitetura em 2-3 minutos
- [ ] Mostrar execucao da aplicacao
- [ ] Mostrar execucao da suite de testes
- [ ] Destacar melhorias tecnicas realizadas

## 6. Comandos rapidos

Compilar:

```bash
javac -d bin src\app\Main.java src\app\console\ConsoleInput.java src\app\menu\AdminMenu.java src\app\menu\UsuarioMenu.java src\app\view\Mensagens.java src\services\RestauranteService.java src\util\LimparTerminal.java src\model\*.java src\model\item\*.java src\tests\*.java
```

Executar app:

```bash
java -cp bin app.Main
```

Executar testes:

```bash
java -cp bin tests.TestRunner
```
