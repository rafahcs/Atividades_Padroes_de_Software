package Estrategias;

public abstract class Strategies {
    /**
     * Executa a estratégia.
     */
    public abstract void execute();

    /**
     * Nome legível da estratégia para exibição.
     */
    public String getName() {
        return getClass().getSimpleName();
    }
}
