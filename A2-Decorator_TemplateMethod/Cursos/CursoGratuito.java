package Cursos;

public class CursoGratuito extends Curso{
	protected static double valorCurso = 0;

	/*public CursoGratuito(Curso c){
		super(c);
		valorCurso = 0;
	}*/

	@Override
    protected void atividades(){
		for(int i = 1; i < 4; i++)
			System.out.println("Atividade " + i);
    }
	
	@Override
    protected void prazoCurso() {
    	System.out.println("15 dias de curso");
    }
	
	@Override
	protected void avaliacoes() {
		for(int i = 1; i < 5; i++)
			System.out.println("Avaliacao " + i);
	}
	
	public String toString(){
		return "Curso Gratuito";
	}
}
