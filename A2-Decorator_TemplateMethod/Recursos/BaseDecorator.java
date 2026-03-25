package Recursos;

public class BaseDecorator implements IRecurso{
	
	protected IRecurso wrappe;
	
    BaseDecorator(IRecurso recurso){
        this.wrappe = recurso;
    }
    
    @Override
    public void estudar() {
    	wrappe.estudar();
    }
}
