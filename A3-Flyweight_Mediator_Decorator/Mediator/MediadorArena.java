package Mediator;
import Personagens.IPersonagem;

public class MediadorArena {
    
    
    public void processarAcao(IAcoes acao, IPersonagem executor, IPersonagem alvo) {
        
        System.out.println("\n[SISTEMA DE BATALHA]");      
        acao.executar(executor, alvo);
        
       
        if (alvo.getVida() <= 0) {
            System.out.println("AVISO: " + alvo.getNome() + " foi derrotado!");
        } else {
            System.out.println("Vida restante de " + alvo.getNome() + ": " + alvo.getVida());
        }
    }
}