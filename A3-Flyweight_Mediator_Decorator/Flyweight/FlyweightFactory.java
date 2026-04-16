package Flyweight;
import java.util.HashMap;
import java.util.Map;

import Personagens.TipoPersonagem;

public class FlyweightFactory {
    private static final Map<String, TipoPersonagem> tipos = new HashMap<>();

    
    public static TipoPersonagem getTipo(String nome, String textura, int atk, int def) {
        if (!tipos.containsKey(nome)) {
            tipos.put(nome, new TipoPersonagem(nome, textura, atk, def));
            System.out.println("=> Criando novo Flyweight: " + nome);
        }
        return tipos.get(nome);
    }
    
}