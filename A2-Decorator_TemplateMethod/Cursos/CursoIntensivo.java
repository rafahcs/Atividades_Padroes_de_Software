package Cursos;

public class CursoIntensivo extends Curso{
	protected static double valorCurso = 49.90;

	@Override
    protected void atividades(){
		for(int i = 1; i < 4; i++)
			System.out.println("Atividade " + i);
    }
	
	@Override
    protected void prazoCurso() {
    	System.out.print("3 meses de curso\n");
    }
	
	@Override
	protected void avaliacoes() {
		for(int i = 1; i < 5; i++)
			System.out.println("Avaliacao " + i);
	}
	
	protected void atividadesAvancadas(int quantidade) {
		super.atividadesAvancadas(4);
	}
	
	protected void avaliacoesAvancadas(int quantidade) {
		super.avaliacoesAvancadas(0);
	}

	@Override
	protected void certificado(){
		System.out.println("Certificado digital disponível");
	}

	public String toString(){
		return "Curso Intensivo";
	}
}
