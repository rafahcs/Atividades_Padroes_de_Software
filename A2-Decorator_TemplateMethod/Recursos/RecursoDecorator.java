package Recursos;

public class RecursoDecorator implements Recurso{
	/*protected RecursoDecorator m1;
	
    protected RecursoDecorator(RecursoDecorator recurso){
        this.m1 = recurso;
    }*/
    
    public double somaRecursos() {
    	return MaterialComplementar.valor + MaterialIndividual.valor + ForumExclusivo.valor + AulasAovivo.valor;
    }
}
