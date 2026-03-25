package Cursos;
import Recursos.IRecurso;

public class CursoAdapterRecurso implements IRecurso{
	private Curso nomeCurso;
	
	public CursoAdapterRecurso(Curso c) {
		this.nomeCurso = c;
	}
	
	@Override
	public void estudar() {
		nomeCurso.iniciarCurso(nomeCurso);
	}
}
