package Cursos;

public class CursoPremium extends Curso{
	protected static double valorCurso = 99.90;

	/*public CursoPremium(Curso c){
		super(c);
		valorCurso = 99.90;
	}*/

	@Override
    protected void atividades(){
		for(int i = 1; i < 4; i++)
			System.out.println("Atividade " + i);
    }
	
	@Override
    protected void prazoCurso() {
    	System.out.println("6 meses de curso");
    }
	
	@Override
	protected void avaliacoes() {
		for(int i = 1; i < 5; i++)
			System.out.println("Avaliacao " + i);
	}
	
	protected void atividadesAvancadas() {
		super.atividadesAvancadas();
	}
	
	protected void avaliacoesAvancadas() {
    	super.atividadesAvancadas();
    }

	public String toString(){
		return "Curso Premium";
	}
}
