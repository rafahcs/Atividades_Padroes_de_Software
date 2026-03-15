import Estrategias.Agressividade;
import Estrategias.Defensividade;
import Game.CreatorUnit;
import Game.CreatorUnitA;
import Game.CreatorUnitB;
import Game.GameContext;
import Game.IUnit;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GameContext context = new GameContext();

        while (true) {
            
            System.out.println("Escolha a unidade militar que deseja usar:");
            System.out.println(" 'A' para a Unidade A");
            System.out.println(" 'B' para a Unidade B");
            System.out.println("Digite 'S' para Sair");
            System.out.print("Opção: ");

            String unitChoice = scanner.nextLine();

            if (unitChoice.equalsIgnoreCase("S")) {
                System.out.println("Encerrando a aplicação.");
                break;
            }

            CreatorUnit factory;
            if (unitChoice.equalsIgnoreCase("A")) {
                factory = new CreatorUnitA();
            } else if (unitChoice.equalsIgnoreCase("B")) {
                factory = new CreatorUnitB();
            } else {
                System.out.println("Opção inválida! Tente novamente.");
                continue;
            }

            IUnit unit = factory.createUnit();
            context.setUnit(unit);

            System.out.println("Escolha a estratégia de batalha:");
            System.out.println("'A' para Agressividade");
            System.out.println("'B' para Defensividade");
            System.out.print("Opção: ");

            String strategyChoice = scanner.nextLine();

            if (strategyChoice.equalsIgnoreCase("A")) {
                context.setStrategy(new Agressividade());
            } else if (strategyChoice.equalsIgnoreCase("B")) {
                context.setStrategy(new Defensividade());
            } else {
                System.out.println("Opção inválida!");
                continue;
            }

            System.out.println("\n\nGerando uma nova batalha...");	
            context.execute();
			System.out.println("Pressione Enter para continuar...");
			scanner.nextLine(); // Pausa para o usuário ler os resultados antes de continuar
        }

        scanner.close();
    }

}
