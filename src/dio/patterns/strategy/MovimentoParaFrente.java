package dio.patterns.strategy;

public class MovimentoParaFrente implements Movimento {
    @Override
    public void andar() { System.out.println('↓'); }
}
