package Cursos;
import Recursos.RecursoDecorator;

public class CursoAdapterRecurso extends RecursoDecorator {
	
	public double valorRecursos(){
		return super.somaRecursos();
	}
}
