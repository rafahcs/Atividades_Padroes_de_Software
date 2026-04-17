package Decorator;
import Personagens.IPersonagem;

public abstract class HabilidadesDecorator implements IPersonagem {
    protected IPersonagem personagemDecorado;

    //Este é o decorador das Habilidades: 
    //Armadura Encantada, Espada Flamejante, Escudo Indestrutível, Poção de Fúria
    public HabilidadesDecorator(IPersonagem personagem) {
        this.personagemDecorado = personagem;
    }

    @Override 
    public int getAtaque() { 
        return personagemDecorado.getAtaque(); 
    }

    @Override
    public int getDefesa() { 
        return personagemDecorado.getDefesa(); 
    }

    @Override
    public String getNome() { 
        return personagemDecorado.getNome(); 
    }

    @Override 
    public int getVida() { 
        return personagemDecorado.getVida(); 
    }

    @Override 
    public void receberDano(int dano) { 
        personagemDecorado.receberDano(dano); 
    }

    @Override
    public int getVelocidade(){
        return personagemDecorado.getVelocidade();
    }
}
