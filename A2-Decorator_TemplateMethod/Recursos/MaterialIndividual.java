package Recursos;

/**
 * Decorador concreto: Material Individual (+R$50).
 * 
 * Exemplo de uso do padrão Decorator:
 * - Adiciona R$50 ao valor total
 * - Pode ser combinado com outros decoradores
 * - Encadeamento: new MaterialIndividual(new AulasAovivo())
 */
public class MaterialIndividual extends RecursoDecorator {
    protected static double valor = 50;

    public MaterialIndividual() {
        super();
    }

    public MaterialIndividual(IRecurso componente) {
        super(componente);
    }

    @Override
    public double somaRecursos() {
        return super.somaRecursos() + valor;
    }
}
