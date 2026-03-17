package Estrategias;

public class Battle {
    private Strategies strategy;

    public Battle(Strategies strategy) {
        this.strategy = strategy;
    }
    
    public void setStrategy(Strategies strategy) {
        this.strategy = strategy;
    }

    public void execute() {
        if (strategy != null) {
            strategy.execute();
        } else {
            System.out.println("Nenhuma estratégia definida para a batalha.");
        }
    }
}
