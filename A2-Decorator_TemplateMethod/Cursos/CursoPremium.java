package Cursos;

public class CursoPremium extends Curso{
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
	
	@Override
	protected void atividadesAvancadas(Curso c) {
    	System.out.println("Curso Premium / Curso Intensivo");
    }
	
	@Override
	protected void avaliacoesAvancadas(Curso c) {
    	System.out.println("Curso Premium / Curso Intensivo");
    }
}
