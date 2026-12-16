package dio.patterns.strategy;

import dio.patterns.singleton.CorEnum;

public enum MovimentoEnum {
    FRENTE {
        @Override
        public void andar(CorEnum cor) {
            falar(cor, "↑\n↑\n↑\n");
        }
    },
    TRAS {
        @Override
        public void andar(CorEnum cor) {
            falar(cor, "↓\n↓\n↓\n");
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
