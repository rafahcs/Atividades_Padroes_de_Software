package Mediator;
import Personagens.IPersonagem;

public class Velocidade implements IAcoes{
    
    @Override
    public void executar(IPersonagem executor, IPersonagem alvo) {
        int velocidade = executor.getAtaque();

        System.out.println("\t[VELOCIDADE] " + executor.getNome() + " ganhou velocidade " + velocidade);
    }
}
