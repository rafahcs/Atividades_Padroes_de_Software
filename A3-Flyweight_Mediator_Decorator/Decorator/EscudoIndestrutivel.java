package Decorator;
import Personagens.IPersonagem;

public class EscudoIndestrutivel extends HabilidadesDecorator{
    
    public EscudoIndestrutivel(IPersonagem p) {
        super(p);
        System.out.println("\t" + super.getNome() + " equipou: Escudo Indestrutível (+15 de defesa).");
    }

    @Override
    public int getDefesa() {
        return super.getDefesa() + 15;
    } 
}
