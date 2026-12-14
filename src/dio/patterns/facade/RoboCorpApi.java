package dio.patterns.facade;

import dio.patterns.singleton.Robo;

import java.time.Duration;

import static dio.patterns.facade.EsperaUtils.aguardar;
import static dio.patterns.singleton.TipoEnum.MILITAR;

public class RoboCorpApi {

    /**
     * A verificação diz respeito ao robô, portanto passamos a entidade e não apenas o tipo.
     */
    public boolean verificarPermissaoGovernamental(Robo robo) {
        System.out.println("Verificando permissão...");
        aguardar(Duration.ofMillis(500));
        return robo.getTipo() == MILITAR;
    }
}
