package Recursos;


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
