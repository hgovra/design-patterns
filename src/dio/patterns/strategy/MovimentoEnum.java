package dio.patterns.strategy;

public enum MovimentoEnum {
    FRENTE {
        @Override
        public void andar() {
            System.out.println("↑");
            System.out.println("↑");
            System.out.println("↑\n");
        }
    },
    TRAS {
        @Override
        public void andar() {
            System.out.println("↓");
            System.out.println("↓");
            System.out.println("↓\n");
        }
    },
    ESQUERDA {
        @Override
        public void andar() {
            System.out.println("← ← ←\n");
        }
    },
    DIREITA {
        @Override
        public void andar() {
            System.out.println("→ → →\n");
        }
    };

    public abstract void andar();
}
