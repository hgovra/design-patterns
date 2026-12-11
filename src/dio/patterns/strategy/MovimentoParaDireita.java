package dio.patterns.strategy;

public class MovimentoParaDireita implements Movimento {
    @Override
    public void andar() {
        System.out.println('→');
    }
}
