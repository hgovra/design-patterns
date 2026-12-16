package dio.patterns.facade;

import dio.patterns.singleton.TipoEnum;

import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Supplier;
import java.util.random.RandomGenerator;

public class FerramentaService {

    private final Supplier<RandomGenerator> random;

    public FerramentaService() {
        this(ThreadLocalRandom::current);
    }

    public FerramentaService(Supplier<RandomGenerator> random) {
        this.random = Objects.requireNonNull(random, "random é obrigatório");
    }

    public UtensilioEnum sortearUtensilio() {
        return sortear(UtensilioEnum.class);
    }

    public ArmaEnum sortearArma() {
        return sortear(ArmaEnum.class);
    }

    private <E extends Enum<E>> E sortear(Class<E> tipo) {
        E[] valores = tipo.getEnumConstants();
        return valores[random.get().nextInt(valores.length)];
    }

    public Ferramenta sortearPara(TipoEnum tipo) {
        return switch (tipo) {
            case DOMESTICO -> sortearUtensilio();
            case MILITAR -> sortearArma();
        };
    }
}