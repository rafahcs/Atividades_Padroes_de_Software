package Recursos;

public class MaterialComplementar extends BaseDecorator{
	 
	public MaterialComplementar(IRecurso rec) {
		super(rec);
	}
	
	public void estudar(){
	   System.out.println("Material complementar disponível");
	}

}
