package Recursos;

/**
 * Classe base do padrão Decorator para recursos de cursos.
 * 
 * O Decorator permite adicionar responsabilidades dinamicamente a um objeto,
 * fornecendo uma alternativa à extensão de subclasses. Cada decorador encapsula
 * um IRecurso e adiciona seu próprio valor ao total.
 * 
 * Estrutura:
 * - componente: referência ao próximo decorador (ou null se for o último)
 * - somaRecursos(): delega ao componente e retorna 0 se nulo
 * - Isso permite encadeamento: MaterialIndividual -> AulasAovivo -> ForumExclusivo
 */
public class RecursoDecorator implements IRecurso {

    protected IRecurso componente;

    public RecursoDecorator() {
        this.componente = null;
    }

    public RecursoDecorator(IRecurso componente) {
        this.componente = componente;
    }

    @Override
    public double somaRecursos() {
        return componente == null ? 0 : componente.somaRecursos();
    }

    public void setComponente(IRecurso componente) {
        this.componente = componente;
    }
}
