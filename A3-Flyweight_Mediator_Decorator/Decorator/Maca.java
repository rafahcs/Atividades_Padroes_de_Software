package Decorator;
import Personagens.IPersonagem;

public class Maca extends HabilidadesDecorator {
    public Maca(IPersonagem p) { 
        super(p); 
        System.out.println("\t" + super.getNome() + " equipou: Maca (+20 de ataque).");
    }
    @Override public int getAtaque() { return super.getAtaque() + 20; }
     
    
}