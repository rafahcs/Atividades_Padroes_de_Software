package Mediator;
import Personagens.IPersonagem;

public class MediadorArena {
    
    
    public void processarAcao(IAcoes acao, IPersonagem executor, IPersonagem alvo) {
        
        //Aqui é onde ocorrem as batalhas
        //executar() realiza uma ação de um personagem 'executor' em direção ao personagem 'alvo'

        System.out.println("\n[SISTEMA DE BATALHA]");      
        acao.executar(executor, alvo);
        
        //Aqui a vida é reduzida conforme os danos sofridos 
        if (alvo.getVida() <= 0) {
            System.out.println("AVISO: " + alvo.getNome() + " foi derrotado!");
        } else {
            System.out.println("Vida restante de " + alvo.getNome() + ": " + alvo.getVida());
        }
    }
}