package Mediator;

import Personagens.IPersonagem;

public class Magia implements IAcoes {
    @Override
    public void executar(IPersonagem executor, IPersonagem alvo) {
        int poderMagico = executor.getAtaque();
        int defesaReduzida = alvo.getDefesa() / 2;
        
        int danoFinal = poderMagico - defesaReduzida;
        
        if (danoFinal < 10) danoFinal = 10; 

        alvo.receberDano(danoFinal);

        System.out.println("\t[MAGIA] " + executor.getNome() + " lançou um feitiço em " + alvo.getNome());
        System.out.println("\t>> O feitiço perfurou a armadura! Dano: " + danoFinal);
    }

    
}
