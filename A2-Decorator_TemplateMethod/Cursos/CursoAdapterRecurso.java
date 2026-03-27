package Cursos;
import Recursos.IRecurso;
import Recursos.RecursoDecorator;

/**
 * Adapter que liga o padrão Decorator ao padrão Template Method.
 * 
 * Usa herança de RecursoDecorator e adapta o método somaRecursos() para valorRecursos().
 * Fornece adicionarRecurso() para injetar decoradores nos cursos.
 * 
 * Padrão: Adapter + Template Method + Decorator
 */
public class CursoAdapterRecurso extends RecursoDecorator {

    public CursoAdapterRecurso() {
        super();
    }

    public CursoAdapterRecurso(IRecurso componente) {
        super(componente);
    }

    public double valorRecursos() {
        return super.somaRecursos();
    }

    public void adicionarRecurso(IRecurso recurso) {
        super.setComponente(recurso);
    }
}
