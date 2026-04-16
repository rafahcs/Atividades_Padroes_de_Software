package Mediator;
import Personagens.IPersonagem;

public interface IAcoes {
    void executar(IPersonagem executor, IPersonagem alvo);
}