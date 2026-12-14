package dio.patterns.strategy;

public enum MovimentoEnum {
    FRENTE {
        @Override
        public void andar() {
            System.out.println("↑");
            System.out.println("↑");
            System.out.println("↑");
        }
    },
    TRAS {
        @Override
        public void andar() {
            System.out.println("↓");
            System.out.println("↓");
            System.out.println("↓");
        }
    },
    ESQUERDA {
        @Override
        public void andar() {
            System.out.println("← ← ←");
        }
    },
    DIREITA {
        @Override
        public void andar() {
            System.out.println("→ → →");
        }
    };

    public abstract void andar();
}
