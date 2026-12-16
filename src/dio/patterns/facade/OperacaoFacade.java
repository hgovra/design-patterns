package dio.patterns.facade;

import dio.patterns.singleton.Robo;

import java.time.Duration;
import java.util.Objects;

import static dio.patterns.facade.EsperaUtils.aguardar;
import static dio.patterns.singleton.TipoEnum.DOMESTICO;

public class OperacaoFacade {

    private final Robo robo;
    private final RoboCorpApi api;
    private final FerramentaService ferramentas;

    /**
     * Construtor completo: todas as dependências vêm de fora (testável)
     */
    public OperacaoFacade(Robo robo,
                          RoboCorpApi api,
                          FerramentaService ferramentas) {
        this.robo = Objects.requireNonNull(robo, "robo é obrigatório");
        this.api = Objects.requireNonNull(api, "api é obrigatória");
        this.ferramentas = Objects.requireNonNull(ferramentas, "ferramentas é obrigatório");
    }

    /**
     * Construtor de conveniência para o uso comum no main
     */
    public OperacaoFacade(Robo robo) {
        this(robo, new RoboCorpApi(), new FerramentaService());
    }

    public void limparCasa() {
        var ferramenta = ferramentas.sortearPara(robo.getTipo());
        falar("Limpando a casa com " + ferramenta.nome() + "...\n");
        aguardar(Duration.ofSeconds(3));
        falar(resultadoLimpeza() + "\n");
        aguardar(Duration.ofSeconds(1));
    }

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

    public void cochilar(Runnable esperarDespertar) {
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

        roncando.setDaemon(true);
        roncando.start();
        try {
            esperarDespertar.run();
        } finally {
            roncando.interrupt();
        }

        esperarFim(roncando);

        String aviso = robo.getTipo() == DOMESTICO ? "Acordei!" : "Pronto para o combate!";
        falar(aviso + "\n");
    }

    // ---- detalhes internos, escondidos do cliente ----

    private String resultadoLimpeza() {
        return switch (robo.getTipo()) {
            case DOMESTICO -> "A casa está limpa.";
            case MILITAR -> "A casa não existe mais (nem a sujeira).";
        };
    }

    private void falar(String mensagem) {
        System.out.println(robo.getCor().colorir(mensagem));
    }

    private void esperarFim(Thread thread) {
        try {
            thread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}