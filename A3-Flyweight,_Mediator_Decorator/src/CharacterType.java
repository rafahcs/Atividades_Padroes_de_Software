import java.util.HashMap;
import java.util.Map;

public class CharacterType {
    private String type;
    private String texture;
    private String animations;
    private int baseAtk, baseDef, baseSpeed;

    public CharacterType(String type, String texture, String animations, int atk, int def, int speed) {
        this.type = type;
        this.texture = texture;
        this.animations = animations;
        this.baseAtk = atk;
        this.baseDef = def;
        this.baseSpeed = speed;
    }

    public void display() {
        System.out.println("Tipo: " + type + " [Textura: " + texture + "]");
    }

    // Getters para os atributos base
    public int getBaseAtk() { return baseAtk; }
    public int getBaseDef() { return baseDef; }
}

// Factory: Garante o compartilhamento
class CharacterFactory {
    private static Map<String, CharacterType> types = new HashMap<>();

    public static CharacterType getType(String name, String tex, String anim, int atk, int def, int spd) {
        if (!types.containsKey(name)) {
            types.put(name, new CharacterType(name, tex, anim, atk, def, spd));
            System.out.println("-> Criando novo Flyweight: " + name);
        }
        return types.get(name);
    }
}
