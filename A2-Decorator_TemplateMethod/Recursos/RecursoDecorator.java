package Recursos;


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
