package dio.patterns.singleton;

import java.util.concurrent.ThreadLocalRandom;

public enum CorEnum {
    PADRAO("\u001B[0m"),
    AMARELO("\u001B[33m"),
    VERMELHO("\u001B[31m"),
    AZUL("\u001B[34m"),
    CAMUFLAGEM("\u001B[38;5;64m") {
        @Override
        public String colorir(String texto) {
            var sb = new StringBuilder();
            for (int i = 0; i < texto.length(); i++) {
                sb.append(TONS_CAMUFLAGEM[ThreadLocalRandom.current().nextInt(TONS_CAMUFLAGEM.length)])
                        .append(texto.charAt(i));
            }
            return sb.append(RESET).toString();
        }
    };

    public static final String RESET = "\u001B[0m";
    private static final String[] TONS_CAMUFLAGEM = {
            "\u001B[38;5;22m",  // verde-escuro
            "\u001B[38;5;64m",  // oliva
            "\u001B[38;5;94m",  // marrom
            "\u001B[38;5;101m"  // cáqui
    };

    private final String codigoAnsi;

    CorEnum(String codigoAnsi) {
        this.codigoAnsi = codigoAnsi;
    }

    public String getCodigoAnsi() {
        return codigoAnsi;
    }

    public String colorir(String texto) {
        return codigoAnsi + texto + RESET;
    }
}
