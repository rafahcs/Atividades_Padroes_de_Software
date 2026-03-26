package Cursos;

//import Recursos.*;
public abstract class Curso extends CursoAdapterRecurso{

	/*public Curso(Curso c){
		super(c);
	}*/

	public void iniciarCurso(Curso c) {
		System.out.println(c.toString());
		if(c instanceof CursoGratuito){
			atividades();
			prazoCurso();
			avaliacoes();
			valorTotal(c);
		} else if( c instanceof CursoIntensivo){
			atividades();
			prazoCurso();
			avaliacoes();
			atividadesAvancadas(); 
			valorTotal(c);
		} else{
			atividades();
			prazoCurso();
			avaliacoes();
			atividadesAvancadas(); 
			avaliacoesAvancadas(); 
			valorTotal(c);
		}
		System.out.println("---------");
	};
	
    protected abstract void atividades();
	protected abstract void prazoCurso();
    protected abstract void avaliacoes();
    
    protected void atividadesAvancadas() {
    	for(int i = 1; i < 5; i++)
    		System.out.println("Atividade avançada " + i );
    } 
    
    protected void avaliacoesAvancadas() {
    	for(int i = 1; i < 5; i++)
    		System.out.println("Avaliação avançada " + i);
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
		System.out.println(valorCurso(c) + valorRecursos());
	}
}
