package dio.patterns.facade;

public enum ArmaEnum implements Ferramenta {
    METRALHADORA("metralhadora"),
    CANHAO_LASER("canhão laser"),
    MISSIL_TELEGUIADO("míssil teleguiado"),
    BOMBA_NUCLEAR("bomba nuclear");

    private final String arma;

    ArmaEnum(String arma) {
        this.arma = arma;
    }

    @Override
    public String nome() {
        return arma;
    }
}
