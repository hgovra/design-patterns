package dio.patterns.singleton;

import dio.patterns.strategy.Movimento;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

import static dio.patterns.singleton.Cor.BRANCO;
import static dio.patterns.singleton.Tipo.DOMESTICO;

public final class Robo {

    private static final AtomicReference<Robo> INSTANCE = new AtomicReference<>();

    private final String nome;
    private final Cor cor;
    private final Tipo tipo;
    private Movimento movimento;

    /**
     * Cria o robô com as opções do usuário ou com opções padrão.
     */
    private Robo(String nome, Cor cor, Tipo tipo) {
        this.nome = Objects.requireNonNullElse(nome, "Roboto");
        this.cor = Objects.requireNonNullElse(cor, BRANCO);
        this.tipo = Objects.requireNonNullElse(tipo, DOMESTICO);
    }

    /**
     * Configura a criação do robô. Só pode ser chamado uma vez.
     */
    public static Robo configurar(String nome, Cor cor, Tipo tipo) {
        Robo novo = new Robo(nome, cor, tipo);
        if (!INSTANCE.compareAndSet(null, novo)) {
            throw new IllegalStateException("Robô já configurado! Para adquirir um novo, entre em contato com nosso setor de vendas.");
        }
        return novo;
    }

    /**
     * Devolve o robô já criado.
     */
    public static Robo getInstance() {
        Robo robo = INSTANCE.get();
        if (robo == null) {
            throw new IllegalStateException("O robô ainda não foi configurado! Chame configurar() primeiro.");
        }
        return robo;
    }
}
