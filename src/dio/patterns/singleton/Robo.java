package dio.patterns.singleton;

import dio.patterns.strategy.MovimentoEnum;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

import static dio.patterns.singleton.CorEnum.AZUL;
import static dio.patterns.singleton.TipoEnum.DOMESTICO;

public final class Robo {

    private static final AtomicReference<Robo> INSTANCIA = new AtomicReference<>();

    private final TipoEnum tipo;
    private final CorEnum cor;
    private final String nome;
    private MovimentoEnum movimento;

    /**
     * Cria o robô com as opções do usuário ou com opções padrão.
     */
    private Robo(TipoEnum tipo, CorEnum cor, String nome) {
        this.tipo = Objects.requireNonNullElse(tipo, DOMESTICO);
        this.cor = Objects.requireNonNullElse(cor, AZUL);
        this.nome = Objects.requireNonNullElse(nome, "Roboto");
    }

    /**
     * Configura a criação do robô. Só pode ser chamado uma vez.
     */
    public static Robo configurar(TipoEnum tipo, CorEnum cor, String nome) {
        Robo novo = new Robo(tipo, cor, nome);
        if (!INSTANCIA.compareAndSet(null, novo)) {
            throw new IllegalStateException("Robô já configurado! Para adquirir um novo, entre em contato com nosso setor de vendas.");
        }
        return novo;
    }

    /**
     * Devolve o robô já criado.
     */
    public static Robo getInstancia() {
        Robo robo = INSTANCIA.get();
        if (robo == null) {
            throw new IllegalStateException("O robô ainda não foi configurado! Chame configurar() primeiro.");
        }
        return robo;
    }

    public TipoEnum getTipo() {
        return tipo;
    }

    public CorEnum getCor() {
        return cor;
    }

    public void cumprimentar() {
        String saudacao = tipo == DOMESTICO ? "Olá!" : "Saudações.";

        System.out.println(cor.colorir(saudacao + " Meu nome é " + nome + ".\n"));
    }

    public void locomover(MovimentoEnum movimento) {
        movimento.andar(cor);
    }
}
