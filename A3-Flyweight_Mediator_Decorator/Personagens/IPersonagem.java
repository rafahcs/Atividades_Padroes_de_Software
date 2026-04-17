package Personagens;
public interface IPersonagem {
    int getAtaque();
    int getDefesa();
    String getNome();
    void receberDano(int dano);
    int getVida();
    int getVelocidade();
}