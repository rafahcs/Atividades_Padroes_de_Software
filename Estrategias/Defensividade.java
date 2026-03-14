package Estrategias;

public class Defensividade extends Strategies{
	public Strategies execute(String data) {
		System.out.println("Escolhida estrategia Defensividade\n");
		return new Defensividade();
	}
}
