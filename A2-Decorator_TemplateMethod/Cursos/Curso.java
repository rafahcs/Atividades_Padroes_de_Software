package Cursos;

public abstract class Curso extends CursoAdapterRecurso {

	public void iniciarCurso(Curso c) {
		System.out.println(c.toString());
		
		System.out.print("Duracao: ");
		prazoCurso();
		atividades();
		avaliacoes();
		atividadesAvancadas(0); 
		avaliacoesAvancadas(0); 
		valorTotal(c);
		certificado();
		System.out.println("Fim do curso.\n\n\n");
	}
	
	protected abstract void atividades();
	protected abstract void prazoCurso();
    protected abstract void avaliacoes();
    protected abstract void certificado();

    protected void atividadesAvancadas(int quantidade) {
		for(int i = 1; i <= quantidade; i++)
			System.out.println("Atividade avancada " + i );
    	
    } 
    
    protected void avaliacoesAvancadas(int quantidade) {
    	for(int i = 1; i <= quantidade; i++)
    		System.out.println("Avaliacao avancada " + i);	
    }

	protected double valorCurso(Curso c){
		if( c instanceof CursoGratuito)
			return CursoGratuito.valorCurso;
		else if(c instanceof CursoIntensivo)
			return CursoIntensivo.valorCurso;
		else
			return CursoPremium.valorCurso;
	}

	protected void valorTotal(Curso c){
		System.out.println("Valor total R$" +(valorCurso(c) + valorRecursos()));
	}
}
