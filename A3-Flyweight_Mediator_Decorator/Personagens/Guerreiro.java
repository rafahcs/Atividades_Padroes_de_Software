package Personagens;
import Flyweight.FlyweightFactory;

public class Guerreiro implements IPersonagem {
    private String nome;
    private int vida = 100;
    private TipoPersonagem modelo; 

    public Guerreiro(String nome) {
        this.nome = nome;
        this.modelo = FlyweightFactory.getTipo("Guerreiro", "guerreiro_3d.png", 50, 40, 40);
    }

    @Override 
    public int getAtaque() { 
        return modelo.getAtaqueBase(); 
    }

    @Override 
    public int getDefesa() { 
        return modelo.getDefesaBase(); 
    }

    @Override 
    public String getNome() { 
        return nome + " (" + modelo.getTipo() + ")"; 
    }

    @Override 
    public int getVida() { 
        return vida; 
    }

    @Override 
    public void receberDano(int dano) { 
        this.vida -= dano; 
    }
    
    @Override
    public int getVelocidade(){
        return modelo.getVelocidade();
    }
}
