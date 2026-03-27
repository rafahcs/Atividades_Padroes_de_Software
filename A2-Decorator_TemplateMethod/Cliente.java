//imports
import Cursos.Curso;
import Cursos.CursoGratuito;
import Cursos.CursoIntensivo;
import Recursos.AulasAovivo;
import Recursos.ForumExclusivo;


public class Cliente {

	public static void main(String[] args) {
		
		
		
		//curso gratuito
		Curso c1 = new CursoGratuito();
		c1.iniciarCurso(c1);
		

		
		
		
		Curso c2 = new CursoIntensivo();
		c2.adicionarRecurso(
				new AulasAovivo()    // Adiciona R$30
		);
		c2.iniciarCurso(c2);

		Curso c3 = new Cursos.CursoPremium();
		c3.adicionarRecurso(	
			new ForumExclusivo(      // Adiciona R$20
				new AulasAovivo()    // Adiciona R$30
			)
		);
		c3.iniciarCurso(c3);

		Curso c4 = new Cursos.CursoPremium();
		//sem recursos adicionais
		c4.iniciarCurso(c4);

	
	}

}
