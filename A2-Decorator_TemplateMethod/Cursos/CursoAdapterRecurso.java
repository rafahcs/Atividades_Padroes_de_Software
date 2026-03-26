package Cursos;
import Recursos.RecursoDecorator;

public class CursoAdapterRecurso extends RecursoDecorator {
	
	/*public CursoAdapterRecurso(RecursoDecorator r){
		super(r);
	}*/
	
	public double valorRecursos(){
		return super.somaRecursos();
	}
}
