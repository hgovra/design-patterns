package dio.patterns.facade;

import dio.patterns.singleton.Robo;

import java.time.Duration;
import java.util.Objects;
import java.util.function.Consumer;

import static dio.patterns.facade.EsperaUtils.aguardar;

public class OperacaoFacade {

    private final Robo robo;
    private final RoboCorpApi api;
    private final FerramentaService ferramentas;
    private final Consumer<String> saida;

    /**
     * Construtor completo: todas as dependências vêm de fora (testável)
     */
    public OperacaoFacade(Robo robo, RoboCorpApi api,
                          FerramentaService ferramentas, Consumer<String> saida) {
        this.robo = Objects.requireNonNull(robo, "robo é obrigatório");
        this.api = Objects.requireNonNull(api, "api é obrigatória");
        this.ferramentas = Objects.requireNonNull(ferramentas, "ferramentas é obrigatório");
        this.saida = Objects.requireNonNull(saida, "saida é obrigatória");
    }

    /**
     * Construtor de conveniência para o uso comum no main
     */
    public OperacaoFacade(Robo robo) {
        this(robo, new RoboCorpApi(), new FerramentaService(), System.out::println);
    }

    public void limparCasa() {
        var ferramenta = ferramentas.sortearPara(robo.getTipo());
        saida.accept("Limpando a casa com " + ferramenta.nome() + "...");
        aguardar(Duration.ofSeconds(1));
        saida.accept(resultadoLimpeza());
    }

    // ---- detalhes internos, escondidos do cliente ----

    public boolean atacarInimigo() {
        if (!api.verificarPermissaoGovernamental(robo)) {
            saida.accept("Acesso negado!");
            saida.accept("Esta função tem uso restrito.");
            return false;
        }
        saida.accept("Atacando inimigo com " + ferramentas.sortearArma().nome() + "...");
        aguardar(Duration.ofSeconds(2));
        saida.accept("Alvo eliminado!");
        return true;
    }

    private String resultadoLimpeza() {
        return switch (robo.getTipo()) {
            case DOMESTICO -> "A casa está limpa.";
            default -> "A casa não existe mais (nem a sujeira).";
        };
    }

    private record PlanoLimpeza(String ferramenta, String resultado) {
    }
}