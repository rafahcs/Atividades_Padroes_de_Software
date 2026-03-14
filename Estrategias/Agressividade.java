package Estrategias;

public class Agressividade extends Strategies{
	public Strategies execute(String data) {
		System.out.println("Escolhida estrategia Agressividade\n");
		return new Agressividade();
	}
}
