package Personagens;
import Flyweight.FlyweightFactory;

public class Amazona implements IPersonagem {

    private String nome;
    private int vida = 85;
    private TipoPersonagem modelo;

    public Amazona(String nome) {
        this.nome = nome;
        this.modelo = FlyweightFactory.getTipo("Amazona", "amazona_3d.png", 70, 25);
    }

    @Override public int getAtaque() { return modelo.getAtaqueBase(); }
    @Override public int getDefesa() { return modelo.getDefesaBase(); }
    @Override public String getNome() { return nome + " (" + modelo.getTipo() + ")"; }
    @Override public int getVida() { return vida; }
    @Override public void receberDano(int dano) { this.vida -= dano; }

}
