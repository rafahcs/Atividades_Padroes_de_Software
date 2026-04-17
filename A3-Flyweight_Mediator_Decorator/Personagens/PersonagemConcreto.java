package Personagens;

public class PersonagemConcreto implements IPersonagem {
    private String nome;
    private int vida = 100;
    private TipoPersonagem flyweight; // Referência ao Flyweight

    public PersonagemConcreto(String nome, TipoPersonagem flyweight) {
        this.nome = nome;
        this.flyweight = flyweight;
    }

    @Override 
    public int getAtaque() { 
        return flyweight.getAtaqueBase(); 
    }

    @Override 
    public int getDefesa() { 
        return flyweight.getDefesaBase(); 
    }

    @Override 
    public String getNome() { 
        return nome + " (" + flyweight.getTipo() + ")"; 
    }

    @Override 
    public int getVida() { 
        return vida; 
    }

    @Override 
    public void receberDano(int dano) { 
        this.vida -= dano; 
    }

    public int getVelocidade(){
        return flyweight.getVelocidade();
    }
}