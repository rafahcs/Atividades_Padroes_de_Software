//imports
import Cursos.Curso;
import Cursos.CursoGratuito;
import Cursos.CursoIntensivo;
import Cursos.CursoPremium;


public class Cliente {

	public static void main(String[] args) {
		//teste de cursos  e recursos
		Curso c1 = new CursoGratuito();
		Curso c2 = new CursoPremium();
		Curso c3 = new CursoIntensivo();
		
		c1.iniciarCurso(c1);
		c2.iniciarCurso(c2);
		c3.iniciarCurso(c3);
		
	}

}
