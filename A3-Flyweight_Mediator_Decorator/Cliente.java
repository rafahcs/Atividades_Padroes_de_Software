import Flyweight.*;
import Decorator.*;
import Mediator.*;
import Personagens.Guerreiro;
import Personagens.IPersonagem;
import Personagens.Mago;
import Personagens.PersonagemConcreto;

public class Cliente {
    public static void main(String[] args) {
        MediadorArena arena = new MediadorArena();

        
        IPersonagem m1 = new Mago("Heroi1");
        IPersonagem g1 = new Guerreiro("Heroi2");
        IPersonagem m2 = new Mago("Inimigo1");
        IPersonagem g2 = new Guerreiro("Inimigo2");

        

        

        System.out.println("Status Inicial:");
        exibirStatus(g1);
        exibirStatus(m1);

        
        System.out.println("\nEquipando personagens...");
        g1 = new EspadaFlamejante(g1);
        m1 = new ArmaduraEncantada(m1);

        System.out.println("\nStatus com Equipamentos:");
        exibirStatus(g1);
        exibirStatus(m1);

        //turno do jogador
        arena.processarAcao(new Ataque(), g1, g2);
        arena.processarAcao(new Ataque(), m1, m2);

        //turno do inimigo
        arena.processarAcao(new Ataque(), g2, g1);
        arena.processarAcao(new Ataque(), m2, m1);


        
    }

    public static void exibirStatus(IPersonagem p) {
        System.out.println(p.getNome() + " [Atk: " + p.getAtaque() + " | Def: " + p.getDefesa() + "]");
    }
}
