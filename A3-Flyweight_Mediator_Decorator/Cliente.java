import Flyweight.*;
import Decorator.*;
import Mediator.*;
import Personagens.Guerreiro;
import Personagens.IPersonagem;
import Personagens.Mago;
import Personagens.Amazona;
import Personagens.Arqueiro;


public class Cliente {
    public static void main(String[] args) {
        MediadorArena arena = new MediadorArena();

        
        IPersonagem m1 = new Mago("Heroi1");
        IPersonagem g1 = new Guerreiro("Heroi2");
        IPersonagem m2 = new Mago("Inimigo1");
        IPersonagem g2 = new Guerreiro("Inimigo2");
        IPersonagem a1 = new Amazona("Aliado1");

        

        

        System.out.println("Status Inicial:");
        exibirStatus(g1);
        exibirStatus(m1);
        exibirStatus(a1);
        exibirStatus(m2);
        exibirStatus(g2);
        

        
        System.out.println("\nEquipando personagens...");
        g1 = new EspadaFlamejante(g1);
        m1 = new ArmaduraEncantada(m1);
        a1 = new LancaDourada(a1);

        g2 = new Maca(g2);


        System.out.println("\nStatus com Equipamentos:");
        exibirStatus(g1);
        exibirStatus(m1);
        exibirStatus(a1);
        exibirStatus(m2);
        exibirStatus(g2);
        

        

        //turno do jogador
        arena.processarAcao(new Ataque(), g1, g2); //heroi1 ataca inimigo2
        arena.processarAcao(new Ataque(), m1, m2); //heroi2 ataca inimigo1
        arena.processarAcao(new Ataque(), a1, g2); //aliado1 ataca inimigo1

        //turno do inimigo
        arena.processarAcao(new Ataque(), g2, g1); //inimigo2 ataca heroi1
        arena.processarAcao(new Ataque(), m2, m1); //inimigo1 ataca heroi2


        
    }

    public static void exibirStatus(IPersonagem p) {
        System.out.println(p.getNome() + " [Atk: " + p.getAtaque() + " | Def: " + p.getDefesa() + "]");
    }
}
