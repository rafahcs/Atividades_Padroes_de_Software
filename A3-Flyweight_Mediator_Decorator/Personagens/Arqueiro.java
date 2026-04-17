package Personagens;
import Flyweight.FlyweightFactory;

public class Arqueiro implements IPersonagem {

    private String nome;
    private int vida = 90;
    private TipoPersonagem modelo;

    public Arqueiro(String nome) {
        this.nome = nome;
        this.modelo = FlyweightFactory.getTipo("Arqueiro", "arqueiro_3d.png", 65, 30);
    }

    @Override public int getAtaque() { return modelo.getAtaqueBase(); }
    @Override public int getDefesa() { return modelo.getDefesaBase(); }
    @Override public String getNome() { return nome + " (" + modelo.getTipo() + ")"; }
    @Override public int getVida() { return vida; }
    @Override public void receberDano(int dano) { this.vida -= dano; }

}
