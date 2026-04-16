package Mediator;
import Personagens.IPersonagem;

public class Ataque implements IAcoes {
    @Override
    public void executar(IPersonagem executor, IPersonagem alvo) {
        int dano = executor.getAtaque() - alvo.getDefesa();
        if (dano < 0) dano = 0; // Defesa foi maior que o ataque
        
        alvo.receberDano(dano);
        
        System.out.println("\t[ATAQUE] " + executor.getNome() + " causou " + dano + " de dano em " + alvo.getNome());
    }
}
