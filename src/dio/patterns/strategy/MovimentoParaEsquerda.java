package dio.patterns.strategy;

public class MovimentoParaEsquerda implements Movimento {
    @Override
    public void andar() {
        System.out.println('←');
    }
}
