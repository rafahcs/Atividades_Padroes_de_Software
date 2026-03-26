package Cursos;

public class CursoIntensivo extends Curso{
	protected static double valorCurso = 49.90;

	/*public CursoIntensivo(Curso c){
		super(c);
		valorCurso = 49.90;
	}*/

	@Override
    protected void atividades(){
		for(int i = 1; i < 4; i++)
			System.out.println("Atividade " + i);
    }
	
	@Override
    protected void prazoCurso() {
    	System.out.println("3 meses de curso");
    }
	
	@Override
	protected void avaliacoes() {
		for(int i = 1; i < 5; i++)
			System.out.println("Avaliacao " + i);
	}
	
	protected void atividadesAvancadas() {
		super.atividadesAvancadas();
	}

	public String toString(){
		return "Curso Intensivo";
	}
}
