package Recursos;

public class MaterialIndividual extends BaseDecorator{
	
	public MaterialIndividual(IRecurso rec) {
		super(rec);
	}
	
	public void estudar(){
        System.out.println("Material Individual disponível");
    }

}
