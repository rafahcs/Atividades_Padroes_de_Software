package Recursos;

public class RecursoDecorator implements IRecurso{
    
    public double somaRecursos() {
    	return MaterialComplementar.valor + MaterialIndividual.valor + ForumExclusivo.valor + AulasAovivo.valor;
    }
}
