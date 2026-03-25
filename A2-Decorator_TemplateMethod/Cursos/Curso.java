package Cursos;

public abstract class Curso {
	
	public Curso curso;
	
	public void iniciarCurso(Curso c) {
		atividades();
		atividadesAvancadas(c); //se for premium ou intensivo
		prazoCurso();
		avaliacoes();
		avaliacoesAvancadas(c); //se for apenas premium
		valorCurso();
	};
	
    protected abstract void atividades();
    
    protected void atividadesAvancadas(Curso c1) {
    	for(int i = 1; i < 5; i++)
    		System.out.println("Atividade avançada " + i);
    }
    
    protected abstract void prazoCurso();
    protected abstract void avaliacoes();
    
    protected void avaliacoesAvancadas(Curso c2) {
    	for(int i = 1; i < 5; i++)
    		System.out.println("Avaliação avançada " + i);
    }
    
    protected void valorCurso() {
    	//somar os valores dos recursos 
    	//para premium e intensivo
    }

	

}
