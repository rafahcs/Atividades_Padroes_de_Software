package Recursos;

/**
 * Decorador concreto: Aulas ao Vivo (+R$30).
 * 
 * Exemplo de uso do padrão Decorator:
 * - Adiciona R$30 ao valor total
 * - Pode ser combinado com outros decoradores
 * - Encadeamento: new AulasAovivo(new ForumExclusivo())
 */
public class AulasAovivo extends RecursoDecorator {
    protected static double valor = 30;

    public AulasAovivo() {
        super();
    }

    public AulasAovivo(IRecurso componente) {
        super(componente);
    }

    @Override
    public double somaRecursos() {
        return super.somaRecursos() + valor;
    }
}
