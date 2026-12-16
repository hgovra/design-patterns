package dio.patterns.facade;

import dio.patterns.singleton.CorEnum;
import dio.patterns.singleton.Robo;

import java.time.Duration;
import java.util.Objects;
import java.util.Scanner;

import static dio.patterns.facade.EsperaUtils.aguardar;
import static dio.patterns.singleton.TipoEnum.DOMESTICO;

public class OperacaoFacade {

    private final Robo robo;
    private final CorEnum cor;
    private final RoboCorpApi api;
    private final FerramentaService ferramentas;

    /**
     * Construtor completo: todas as dependências vêm de fora (testável)
     */
    public OperacaoFacade(Robo robo, CorEnum cor, RoboCorpApi api,
                          FerramentaService ferramentas) {
        this.robo = Objects.requireNonNull(robo, "robo é obrigatório");
        this.cor = Objects.requireNonNull(cor, "cor é obrigatória");
        this.api = Objects.requireNonNull(api, "api é obrigatória");
        this.ferramentas = Objects.requireNonNull(ferramentas, "ferramentas é obrigatório");
    }

    /**
     * Construtor de conveniência para o uso comum no main
     */
    public OperacaoFacade(Robo robo, CorEnum cor) {
        this(robo, cor, new RoboCorpApi(), new FerramentaService());
    }

    public void limparCasa() {
        var ferramenta = ferramentas.sortearPara(robo.getTipo());
        falar("Limpando a casa com " + ferramenta.nome() + "...\n");
        aguardar(Duration.ofSeconds(3));
        falar(resultadoLimpeza() + "\n");
        aguardar(Duration.ofSeconds(1));
    }

    // ---- detalhes internos, escondidos do cliente ----

    public void atacarInimigo() {
        if (!api.verificarPermissaoGovernamental(robo)) {
            falar("Acesso negado!");
            falar("Esta função tem uso restrito.\n");
            aguardar(Duration.ofSeconds(1));
            return;
        }
        falar("Atacando inimigo com " + ferramentas.sortearArma().nome() + "...\n");
        aguardar(Duration.ofSeconds(2));
        falar("Alvo eliminado!\n");
        aguardar(Duration.ofSeconds(2));
    }

    private String resultadoLimpeza() {
        return switch (robo.getTipo()) {
            case DOMESTICO -> "A casa está limpa.";
            default -> "A casa não existe mais (nem a sujeira).";
        };
    }

    public void cochilar(Scanner scanner) {
        Thread roncando = new Thread(() -> {
            try {
                while (true) {
                    falar("Z...\n");
                    Thread.sleep(1000);
                }
            } catch (InterruptedException e) {
                // interrompida: hora de acordar
            }
        });

        roncando.start();
        scanner.nextLine();
        roncando.interrupt();

        String aviso = robo.getTipo() == DOMESTICO ? "Acordei!" : "Pronto para o combate!";
        falar(aviso + "\n");
    }

    private void falar(String mensagem) {
        System.out.println(cor.colorir(mensagem));
    }
}