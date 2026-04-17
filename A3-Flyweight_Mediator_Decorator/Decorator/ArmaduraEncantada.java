package Decorator;
import Personagens.IPersonagem;

public class ArmaduraEncantada extends HabilidadesDecorator {
    public ArmaduraEncantada(IPersonagem p) { 
        super(p); 
        System.out.println("\t" + super.getNome() + " equipou: Armadura Encantada (+5 de ataque) (+10 de defesa).");
    }
    @Override 
    public int getAtaque() { 
        return super.getAtaque() + 5; 
    }

    @Override 
    public int getDefesa() { 
        return super.getDefesa() + 10; 
    }
    
}