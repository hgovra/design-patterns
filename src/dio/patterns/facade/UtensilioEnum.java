package dio.patterns.facade;

public enum UtensilioEnum implements Ferramenta {
    VASSOURA("vassoura"),
    ESPANADOR("espanador"),
    ASPIRADOR_PO("aspirador de pó");

    private final String utensilio;

    UtensilioEnum(String utensilio) {
        this.utensilio = utensilio;
    }

    @Override
    public String nome() {
        return utensilio;
    }
}
