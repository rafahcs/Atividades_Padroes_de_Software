// Interface Base
interface Fighter {
    int getAttack();
    int getDefense();
    String getName();
    CharacterType getType();
}

// Classe Concreta (Dados extrínsecos: Nome e Vida)
class CharacterInstance implements Fighter {
    private String name;
    private CharacterType type;
    private int health = 100;

    public CharacterInstance(String name, CharacterType type) {
        this.name = name;
        this.type = type;
    }

    @Override public int getAttack() { return type.getBaseAtk(); }
    @Override public int getDefense() { return type.getBaseDef(); }
    @Override public String getName() { return name; }
    @Override public CharacterType getType() { return type; }
}

// Abstract Decorator
abstract class CharacterDecorator implements Fighter {
    protected Fighter decoratedFighter;
    public CharacterDecorator(Fighter f) { this.decoratedFighter = f; }
    public String getName() { return decoratedFighter.getName(); }
    public CharacterType getType() { return decoratedFighter.getType(); }
}

// Decoradores Concretos
class FireSword extends CharacterDecorator {
    public FireSword(Fighter f) { super(f); }
    @Override public int getAttack() { return decoratedFighter.getAttack() + 10; }
    @Override public int getDefense() { return decoratedFighter.getDefense(); }
}

class IndestructibleShield extends CharacterDecorator {
    public IndestructibleShield(Fighter f) { super(f); }
    @Override public int getAttack() { return decoratedFighter.getAttack(); }
    @Override public int getDefense() { return decoratedFighter.getDefense() + 15; }
}

class EnchantedArmor extends CharacterDecorator {
    public EnchantedArmor(Fighter f) { super(f); }
    @Override public int getAttack() { return decoratedFighter.getAttack() + 5; }
    @Override public int getDefense() { return decoratedFighter.getDefense() + 10; }
}

class FuryPotion extends CharacterDecorator {
    public FuryPotion(Fighter f) { super(f); }
    @Override public int getAttack() { return decoratedFighter.getAttack() + 20; }
    @Override public int getDefense() { return decoratedFighter.getDefense(); }
}