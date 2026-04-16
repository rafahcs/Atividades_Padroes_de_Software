interface BattleMediator {
    void performAttack(Fighter attacker, Fighter target);
}

class ArenaMediator implements BattleMediator {

    @Override
    public void performAttack(Fighter attacker, Fighter target) {
        System.out.println("\n--- COMBATE ---");
        System.out.println(attacker.getName() + " ataca " + target.getName());
        
        int damage = attacker.getAttack() - target.getDefense();
        if (damage < 0) damage = 0;
        
        System.out.println("Dano calculado: " + damage + " (Atk: " + attacker.getAttack() + " vs Def: " + target.getDefense() + ")");
        System.out.println("Resultado: " + target.getName() + " recebeu " + damage + " de dano.");
    }
}