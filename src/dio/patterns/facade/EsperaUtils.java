package dio.patterns.facade;

import java.time.Duration;

public final class EsperaUtils {

    private EsperaUtils() {
        // classe utilitária: não deve ser instanciada
    }

    public static void aguardar(Duration duracao) {
        try {
            Thread.sleep(duracao);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Operação interrompida.", e);
        }
    }
}