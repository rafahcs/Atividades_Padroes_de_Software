package Estrategias;

public abstract class Strategies {

    //Executa a estratégia.
    public abstract void execute();

    // Exibe nome da estratégia escolhida
    public String getName() {
        return getClass().getSimpleName();
    }
}
