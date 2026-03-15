package Game;

import Estrategias.Battle;
import Estrategias.Strategies;

public class GameContext {
    private final Battle battle;
    private IUnit unit;

    public GameContext() {
        this.battle = new Battle(null);
    }

    public void setUnit(IUnit unit) {
        this.unit = unit;
    }

    public void setStrategy(Strategies strategy) {
        this.battle.setStrategy(strategy);
    }

    public void execute() {
        if (unit != null) {
            unit.useUnit();
        } else {
            System.out.println("Nenhuma unidade selecionada.");
        }

        this.battle.execute();
    }
}