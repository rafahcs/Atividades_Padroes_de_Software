
// import Fighter;
// import CharacterType;

public class Cliente {
    public static void main(String[] args) {
        BattleMediator arena = new ArenaMediator();

        // 1. Teste Flyweight: Criando tipos (Guerreiro, Mago, Arqueira)
        CharacterType warriorType = CharacterFactory.getType("Guerreiro", "warrior_v3.png", "walk,slash", 15, 10, 5);
        CharacterType mageType = CharacterFactory.getType("Mago", "mage_v1.png", "walk,cast", 20, 5, 4);
        CharacterType archerType = CharacterFactory.getType("Arqueira", "archer_v2.png", "walk,shoot", 12, 8, 8);

        // 2. Teste Instâncias (Dados extrínsecos: Nomes diferentes usando o mesmo Flyweight)
        Fighter arthur = new CharacterInstance("Arthur", warriorType);
        Fighter merlin = new CharacterInstance("Merlin", mageType);
        Fighter legolas = new CharacterInstance("Legolas", archerType);

        // Exibindo estado inicial
        System.out.println("\n--- ESTADO INICIAL ---");
        printStats(arthur);
        printStats(merlin);

        
        arthur = new FireSword(arthur);
        arthur = new IndestructibleShield(arthur);

        // Merlin usa Poção de Fúria
        merlin = new FuryPotion(merlin);

        System.out.println("\n--- APÓS EQUIPAMENTOS (DECORATORS) ---");
        printStats(arthur); // Esperado: Atk 15+10=25, Def 10+15=25
        printStats(merlin); // Esperado: Atk 20+20=40, Def 5

        // 4. Teste Mediator: Executando batalha
        // Merlin ataca Arthur (40 Atk vs 25 Def = 15 Dano esperado)
        arena.performAttack(merlin, arthur);

        // Legolas ataca Merlin sem itens (12 Atk vs 5 Def = 7 Dano esperado)
        arena.performAttack(legolas, merlin);
    }

    private static void printStats(Fighter f) {
        System.out.println(f.getName() + " (" + f.getType().getBaseAtk() + " Base Atk) -> Atual Atk: " + f.getAttack() + " | Def: " + f.getDefense());
    }
}