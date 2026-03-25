package Recursos;

public class ForumExclusivo extends BaseDecorator{
	
	public ForumExclusivo(IRecurso rec) {
		super(rec);
	}

	public void estudar(){
        System.out.println("Fórum aberto para interação");
    }
}
