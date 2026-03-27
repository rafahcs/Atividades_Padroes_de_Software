package Recursos;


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
