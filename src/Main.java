import dio.patterns.facade.OperacaoFacade;
import dio.patterns.singleton.CorEnum;
import dio.patterns.singleton.Robo;

import java.time.Duration;
import java.util.List;
import java.util.Scanner;

import static dio.patterns.facade.EsperaUtils.aguardar;
import static dio.patterns.singleton.CorEnum.*;
import static dio.patterns.singleton.Robo.configurar;
import static dio.patterns.singleton.TipoEnum.DOMESTICO;
import static dio.patterns.singleton.TipoEnum.MILITAR;
import static dio.patterns.strategy.MovimentoEnum.*;

public class Main {
    static Scanner scanner;
    static Robo robo;
    static OperacaoFacade operacoes;

    public static void main(String[] args) {
        scanner = new Scanner(System.in);

        System.out.println("\n=============");
        System.out.println("ROBOCORP INC.");
        System.out.println("=============\n");
        System.out.println("Configurando o robô...\n");
        aguardar(Duration.ofMillis(1500));

        int opcaoTipo = lerOpcao(scanner, "Informe o modelo desejado.", List.of(
                "Assistente de uso doméstico",
                "Combatente de aplicação militar"), null);
        aguardar(Duration.ofMillis(500));

        int opcaoCor = 0;
        if (opcaoTipo == 1) {
            opcaoCor = lerOpcao(scanner, "Informe a cor desejada para o seu assistente.",
                    List.of("Amarelo", "Vermelho", "Azul"), null);
            aguardar(Duration.ofMillis(500));
        }

        System.out.println("Informe um nome para o modelo.\n");
        String nomeOpcao = scanner.nextLine().trim();
        System.out.println();
        aguardar(Duration.ofMillis(500));

        var tipo = switch (opcaoTipo) {
            case 1 -> DOMESTICO;
            default -> MILITAR;
        };
        var cor = switch (opcaoCor) {
            case 1 -> AMARELO;
            case 2 -> VERMELHO;
            case 3 -> AZUL;
            default -> CAMUFLAGEM;
        };
        var nome = nomeOpcao.isEmpty() ? null : nomeOpcao;

        robo = configurar(tipo, cor, nome);
        operacoes = new OperacaoFacade(robo);

        robo.cumprimentar();
        aguardar(Duration.ofMillis(500));

        mostrarMenuInicial();
    }

    private static int lerOpcao(Scanner scanner, String pergunta, List<String> opcoes, CorEnum cor) {
        if (cor == null) {
            cor = PADRAO;
        }

        while (true) {
            if (pergunta != null) {
                System.out.println(cor.colorir(pergunta) + "\n");
            }

            for (int i = 0; i < opcoes.size(); i++) {
                System.out.println(cor.colorir((i + 1) + " - " + opcoes.get(i)));
            }
            System.out.println();

            String entrada = scanner.nextLine().trim();

            for (int i = 1; i <= opcoes.size(); i++) {
                if (entrada.equals(String.valueOf(i))) {
                    System.out.println();
                    return i;
                }
            }

            System.out.println(cor.colorir("\nOpção inválida. Tente novamente.\n"));
        }
    }

    private static void mostrarMenuInicial() {
        while (true) {
            System.out.println(robo.getCor().colorir("============"));
            System.out.println(robo.getCor().colorir("MENU INICIAL"));
            System.out.println(robo.getCor().colorir("============\n"));

            int opcaoMenu = lerOpcao(scanner, null, List.of(
                    "Locomover",
                    "Atacar inimigo",
                    "Limpar casa",
                    "Entrar em repouso"), robo.getCor());
            aguardar(Duration.ofMillis(500));

            switch (opcaoMenu) {
                case 1 -> locomover();
                case 2 -> operacoes.atacarInimigo();
                case 3 -> operacoes.limparCasa();
                case 4 -> operacoes.cochilar(scanner::nextLine);
            }
        }
    }

    private static void locomover() {
        while (true) {
            int direcao = lerOpcao(scanner, "Selecione a direção para seguir.", List.of(
                    "Frente",
                    "Trás",
                    "Esquerda",
                    "Direita",
                    "VOLTAR AO MENU INICIAL"), robo.getCor());

            switch (direcao) {
                case 1 -> robo.locomover(FRENTE);
                case 2 -> robo.locomover(TRAS);
                case 3 -> robo.locomover(ESQUERDA);
                case 4 -> robo.locomover(DIREITA);
                default -> {
                    return;
                }
            }
        }
    }
}