package Mediator;
import Personagens.IPersonagem;

public class MediadorArena {
    public void realizarAtaque(IPersonagem atacante, IPersonagem alvo) {
       
        System.out.println("\tNovo ataque: " + atacante.getNome() + " ataca " + alvo.getNome());
        
        int dano = atacante.getAtaque() - alvo.getDefesa();
        if (dano < 5) dano = 5; // Dano mínimo

        alvo.receberDano(dano);
        
        System.out.println("\tResultado: Dano causado: " + dano);
        System.out.println("Vida restante de " + alvo.getNome() + ": " + alvo.getVida());
    }
}