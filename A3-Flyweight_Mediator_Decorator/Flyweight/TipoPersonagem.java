package Flyweight;

public class TipoPersonagem {
    private String tipo, textura3D;
    private String[] animacoes;
    private int vida, ataqueBase, defesaBase;


    public TipoPersonagem(String tipo, String textura3D, int ataqueBase, int defesaBase) {
        this.tipo = tipo;
        this.textura3D = textura3D;
        this.animacoes = new String[3]; //ataca, defende e leva dano 
        this.ataqueBase = ataqueBase;
        this.defesaBase = defesaBase;
    }

    public String getTipo() {
        return tipo;
    }

    public int getAtaqueBase() {
        return ataqueBase;
    }

    public int getDefesaBase() {
        return defesaBase;
    }
}
