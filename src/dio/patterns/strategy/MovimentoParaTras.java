package dio.patterns.strategy;

public class MovimentoParaTras implements Movimento {
    @Override
    public void andar() {
        System.out.println('↑');
    }
}
