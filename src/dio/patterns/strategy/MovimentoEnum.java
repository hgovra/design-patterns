package dio.patterns.strategy;

import dio.patterns.singleton.CorEnum;

public enum MovimentoEnum {
    FRENTE {
        @Override
        public void andar(CorEnum cor) {
            falar(cor, "↑");
            falar(cor, "↑");
            falar(cor, "↑\n");
        }
    },
    TRAS {
        @Override
        public void andar(CorEnum cor) {
            falar(cor, "↓");
            falar(cor, "↓");
            falar(cor, "↓\n");
        }
    },
    ESQUERDA {
        @Override
        public void andar(CorEnum cor) {
            falar(cor, "← ← ←\n");
        }
    },
    DIREITA {
        @Override
        public void andar(CorEnum cor) {
            falar(cor, "→ → →\n");
        }
    };

    private static void falar(CorEnum cor, String texto) {
        System.out.println(cor.colorir(texto));
    }

    public abstract void andar(CorEnum cor);
}
