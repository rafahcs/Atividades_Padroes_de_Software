package Cursos;
import Recursos.IRecurso;
import Recursos.RecursoDecorator;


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
