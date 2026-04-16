package Decorator;
import Personagens.IPersonagem;

public class EspadaFlamejante extends HabilidadesDecorator {
    public EspadaFlamejante(IPersonagem p) { 
        super(p); 
        System.out.println("\t" + super.getNome() + " equipou: Espada Flamejante (+10 de ataque).");
    }
    @Override public int getAtaque() { return super.getAtaque() + 10; }
    
}