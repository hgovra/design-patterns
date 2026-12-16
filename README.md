# Design Patterns com Java

Simulador de robô no console, criado para estudar os padrões de projeto **Singleton**, **Strategy** e **Facade** em Java puro, sem frameworks, como tarefa do bootcamp [Itaú - Java com Inteligência Artificial](https://web.dio.me/track/itau-java-com-inteligencia-artificial) da DIO.

Você configura um robô (modelo, cor e nome) e dá ordens a ele por um menu. O comportamento muda conforme o modelo: o assistente doméstico limpa a casa com uma vassoura, espanador ou aspirador de pó. O combatente militar... bem, faça por sua própria conta e risco.

## Funcionalidades

- **Configurar o robô:** modelo doméstico ou militar. O doméstico pode ser amarelo, vermelho ou azul. O militar é sempre camuflado. Se não for fornecido um nome personalizado, um nome padrão será atribuído.
- **Locomover:** frente, trás, esquerda ou direita.
- **Atacar inimigo:** exige permissão governamental, concedida apenas ao modelo militar.
- **Limpar casa:** usa uma ferramenta aleatória de acordo com o modelo.
- **Entrar em repouso:** o robô cochila até você pressionar Enter.

## Padrões aplicados

| Padrão | Onde está | Papel no projeto |
|---|---|---|
| Singleton | [`Robo`](src/dio/patterns/singleton/Robo.java) | Garante um único robô, configurado uma só vez |
| Strategy | [`MovimentoEnum`](src/dio/patterns/strategy/MovimentoEnum.java) | Cada direção define como o robô anda |
| Facade | [`OperacaoFacade`](src/dio/patterns/facade/OperacaoFacade.java) | Reúne permissão, sorteio de ferramentas e esperas em chamadas simples |

### Singleton

O robô precisa de dados do usuário para existir, então a criação e o acesso são separados: `configurar()` cria a instância, e `getInstancia()` a devolve. Uma segunda chamada a `configurar()` lança uma exceção. O `AtomicReference` mantém essa garantia mesmo com várias threads.

### Strategy

Ao invés de implementar uma interface, o padrão foi utilizado dentro de `MovimentoEnum`. Cada constante implementa o próprio `andar()`. O robô recebe um movimento e o executa, sem precisar saber qual é:

```java
robo.locomover(FRENTE);
```

### Facade

O menu chama `limparCasa()`, `atacarInimigo()` ou `cochilar()` sem conhecer as classes envolvidas, como `RoboCorpApi` e `FerramentaService`.

## Como executar

Requer o **JDK 21**.

Na raiz do projeto:

```bash
javac -encoding UTF-8 -d out -sourcepath src src/Main.java
java -cp out Main
```

Se preferir, abra o projeto no IntelliJ IDEA e execute a classe `Main`.

Para encerrar, pressione `Ctrl+C`. As cores dependem de um terminal com suporte a códigos ANSI.

## Estrutura

```
src
├── Main.java            menu e leitura das opções
└── dio/patterns
    ├── singleton        robô, modelos e cores
    ├── strategy         movimentos
    └── facade           operações, ferramentas e permissão
```