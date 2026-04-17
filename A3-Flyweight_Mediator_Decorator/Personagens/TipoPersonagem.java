package Personagens;

public class TipoPersonagem {
    private String tipo, textura3D;
    private int vida, ataqueBase, defesaBase, velocidadeBase;

    
    public TipoPersonagem(String tipo, String textura3D, int ataqueBase, int defesaBase, int velocidadeBase) {
        this.tipo = tipo;
        this.textura3D = textura3D;
        this.ataqueBase = ataqueBase;
        this.defesaBase = defesaBase;
        this.velocidadeBase = velocidadeBase;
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

    public int getVida(){
        return vida;
    }

    public int getVelocidade(){
        return velocidadeBase;
    }
}
