package Cursos;

public class CursoPremium extends Curso{
	protected static double valorCurso = 99.90;
	
	@Override
    protected void atividades(){
		for(int i = 1; i < 4; i++)
			System.out.println("Atividade " + i);
    }
	
	@Override
    protected void prazoCurso() {
    	System.out.print("6 meses de curso\n");
    }
	
	@Override
	protected void avaliacoes() {
		for(int i = 1; i < 5; i++)
			System.out.println("Avaliacao " + i);
	}
	
	protected void atividadesAvancadas(int quantidade) {
		super.atividadesAvancadas(5);
	}
	
	protected void avaliacoesAvancadas(int quantidade) {
		super.avaliacoesAvancadas(5);
	}

	@Override
	protected void certificado(){
		System.out.println("Certificado digital disponível");
	}

	public String toString(){
		return "Curso Premium";
	}
}
