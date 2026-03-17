package Game;

import Estrategias.Battle;
import Estrategias.Strategies;

public class GameContext {
    private final Battle battle;
    private IUnit unit;

    //cria batalha
    public GameContext() {
        this.battle = new Battle(null);
    }

    //setter da unidade militar
    public void setUnit(IUnit unit) {
        this.unit = unit;
    }

    //setter da estrategia escolhida para a unidade
    public void setStrategy(Strategies strategy) {
        this.battle.setStrategy(strategy);
    }

    //escolha da unidade
    public void execute() {
        if (unit != null) {
            unit.useUnit();
        } else {
            System.out.println("Nenhuma unidade selecionada.");
        }

        this.battle.execute();
    }
}