package Recursos;

public class AulasAovivo extends BaseDecorator{
	
	public AulasAovivo(IRecurso rec) {
		super(rec);
	}
	
	public void estudar(){
        System.out.println("Aulas ao vivo disponíveis");
    }
}
