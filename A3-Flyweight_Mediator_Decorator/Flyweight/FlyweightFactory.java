package Flyweight;
import java.util.HashMap;
import java.util.Map;

public class FlyweightFactory {
    private static final Map<String, TipoPersonagem> tipos = new HashMap<>();

    public static TipoPersonagem getTipo(String tipo) {
        if (!tipos.containsKey(tipo)) {
            // Simulação de criação baseada no tipo
            if (tipo.equalsIgnoreCase("Guerreiro")) 
                tipos.put(tipo, new TipoPersonagem("Guerreiro", "tex_guerreiro.png", 50, 40));
            else if (tipo.equalsIgnoreCase("Mago"))
                tipos.put(tipo, new TipoPersonagem("Mago", "tex_mago.png", 70, 20));
            else if (tipo.equalsIgnoreCase("Arqueiro"))
                tipos.put(tipo, new TipoPersonagem("Arqueiro", "tex_arqueiro.png", 60, 30));
            else if (tipo.equalsIgnoreCase("Amazona"))
                tipos.put(tipo, new TipoPersonagem("Amazona", "tex_amazona.png", 60, 35));
        }
        return tipos.get(tipo);
    }
}