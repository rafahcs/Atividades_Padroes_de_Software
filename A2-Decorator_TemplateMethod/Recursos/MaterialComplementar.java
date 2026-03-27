package Recursos;

public class MaterialComplementar extends RecursoDecorator {
    protected static double valor = 20;

    public MaterialComplementar() {
        super();
    }

    public MaterialComplementar(IRecurso componente) {
        super(componente);
    }

    @Override
    public double somaRecursos() {
        return super.somaRecursos() + valor;
    }
}
