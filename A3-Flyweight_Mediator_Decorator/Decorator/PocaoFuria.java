package Decorator;
import Personagens.IPersonagem;

public class PocaoFuria extends HabilidadesDecorator {
    
    public PocaoFuria(IPersonagem p) {
        super(p);
        System.out.println("\t" + super.getNome() + " equipou: Poção de Fúria (+20 de velocidade). ");
    }

    @Override
    public int getVelocidade() {
        return super.getVelocidade() + 20;
    }
}
