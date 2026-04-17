package Decorator;
import Personagens.IPersonagem;

public class LancaDourada extends HabilidadesDecorator {
    public LancaDourada(IPersonagem p) { 
        super(p); 
        System.out.println("\t" + super.getNome() + " equipou: Lanca Dourada (+15 de ataque).");
    }
    @Override public int getAtaque() { return super.getAtaque() + 15; }
     
    
}
