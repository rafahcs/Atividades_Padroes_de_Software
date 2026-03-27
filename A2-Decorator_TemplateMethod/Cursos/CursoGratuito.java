package Cursos;

public class CursoGratuito extends Curso{
	protected static double valorCurso = 0;

	@Override
    protected void atividades(){
		for(int i = 1; i < 4; i++)
			System.out.println("Atividade " + i);
    }
	
	@Override
    protected void prazoCurso() {
    	System.out.print("15 dias de curso\n");
    }
	
	@Override
	protected void avaliacoes() {
		for(int i = 1; i < 5; i++)
			System.out.println("Avaliacao " + i);
	}

	@Override
	protected void atividadesAvancadas(int quantidade) {
		super.atividadesAvancadas(0);
	}

	@Override
	protected void avaliacoesAvancadas(int quantidade) {
		super.atividadesAvancadas(0);
	}
	
	@Override
	protected void certificado(){
		System.out.println("Sem certificado");
	}

	public String toString(){
		return "Curso Gratuito";
	}
}
