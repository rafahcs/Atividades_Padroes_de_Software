import Flyweight.*;
import Decorator.*;
import Mediator.*;
import Personagens.IPersonagem;
import Personagens.PersonagemConcreto;

public class Cliente {
    public static void main(String[] args) {
        MediadorArena arena = new MediadorArena();

        
        IPersonagem g1 = new PersonagemConcreto("Heroi1", FlyweightFactory.getTipo("Guerreiro"));
        IPersonagem m1 = new PersonagemConcreto("Heroi2", FlyweightFactory.getTipo("Mago"));
        
        IPersonagem g2 = new PersonagemConcreto("Inimigo1", FlyweightFactory.getTipo("Guerreiro"));
        IPersonagem a1 = new PersonagemConcreto("Inimigo2", FlyweightFactory.getTipo("Arqueiro"));

        

        System.out.println("Status Inicial:");
        exibirStatus(g1);
        exibirStatus(m1);

        
        g1 = new EspadaFlamejante(g1);
        m1 = new ArmaduraEncantada(m1);

        System.out.println("Status com Equipamentos:");
        exibirStatus(g1);
        exibirStatus(m1);

        //turno do jogador
        arena.realizarAtaque(g1, g2);
        arena.realizarAtaque(m1, g2);
        //turno do inimigo
        arena.realizarAtaque(g2, m1);
        arena.realizarAtaque(g2, g1);
        
    }

    public static void exibirStatus(IPersonagem p) {
        System.out.println(p.getNome() + " [Atk: " + p.getAtaque() + " | Def: " + p.getDefesa() + "]");
    }
}
