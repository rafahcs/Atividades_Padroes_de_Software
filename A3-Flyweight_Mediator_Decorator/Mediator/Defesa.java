package Mediator;
import Personagens.IPersonagem;

public class Defesa implements IAcoes {
    @Override
    public void executar(IPersonagem executor, IPersonagem alvo) {
        
        System.out.println("[DEFESA] " + executor.getNome() + " assumiu postura defensiva (Defesa atual: " + executor.getDefesa() + ")");
    }
}
