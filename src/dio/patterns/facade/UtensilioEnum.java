package dio.patterns.facade;

public enum UtensilioEnum implements Ferramenta {
    VASSOURA("vassoura"),
    RODO("rodo"),
    ASPIRADOR_PO("Aspirador de pó");

    private final String utensilio;

    UtensilioEnum(String utensilio) {
        this.utensilio = utensilio;
    }

    public String nome() {
        return utensilio;
    }
}
