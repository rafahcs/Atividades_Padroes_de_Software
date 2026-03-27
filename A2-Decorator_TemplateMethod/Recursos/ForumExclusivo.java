package Recursos;

public class ForumExclusivo extends RecursoDecorator {
    protected static double valor = 20;

    public ForumExclusivo() {
        super();
    }

    public ForumExclusivo(IRecurso componente) {
        super(componente);
    }

    @Override
    public double somaRecursos() {
        return super.somaRecursos() + valor;
    }
}
