//imports
import Cursos.Curso;
import Cursos.CursoGratuito;
import Cursos.CursoIntensivo;
import Cursos.CursoPremium;
import Recursos.MaterialComplementar;
import Recursos.MaterialIndividual;
import Recursos.AulasAovivo;
import Recursos.ForumExclusivo;

/**
 * Cliente demonstrando o uso de três padrões de software:
 * 
 * 1. TEMPLATE METHOD (na hierarquia Curso):
 *    - Curso define o algoritmo iniciarCurso()
 *    - Subclasses implementam atividades(), prazoCurso(), avaliacoes()
 *    - Variações: CursoGratuito, CursoIntensivo, CursoPremium
 * 
 * 2. DECORATOR (Recursos):
 *    - RecursoDecorator base implementa IRecurso
 *    - Decoradores concretos: MaterialIndividual, AulasAovivo, etc.
 *    - Permite encadear dinamicamente: new MaterialIndividual(new AulasAovivo(...))
 *    - Cada decorador adiciona seu valor (50, 30, 20...)
 * 
 * 3. ADAPTER (CursoAdapterRecurso):
 *    - Conecta Decorator (IRecurso) ao Template Method (Curso)
 *    - Método adicionarRecurso() injeta decoradores nos cursos
 *    - Método valorRecursos() adapta somaRecursos() para o cálculo total
 */
public class Cliente {

	public static void main(String[] args) {
		System.out.println("=== DEMONSTRAÇÃO DE PADRÕES DE SOFTWARE ===\n");
		
		// ========== EXEMPLO 1: Curso sem decoradores ==========
		System.out.println("--- EXEMPLO 1: Curso Gratuito (sem recursos adicionais) ---");
		Curso c1 = new CursoGratuito();
		c1.iniciarCurso(c1);
		System.out.println("Valor total (base + recursos): 0 + 0 = 0.0\n");

		// ========== EXEMPLO 2: Curso com decoradores encadeados ==========
		System.out.println("--- EXEMPLO 2: Curso Premium com 4 decoradores encadeados ---");
		Curso c2 = new CursoPremium();
		// Padrão Decorator: encadeia múltiplos decoradores
		// Cada um adiciona seu valor: 50 + 30 + 20 + 20 = 120
		c2.adicionarRecurso(
			new MaterialIndividual(           // Adiciona R$50
				new AulasAovivo(             // Adiciona R$30
					new ForumExclusivo(      // Adiciona R$20
						new MaterialComplementar() // Adiciona R$20
					)
				)
			)
		);
		c2.iniciarCurso(c2);
		System.out.println("Valor total (base + recursos): 99.90 + 120 = 219.9\n");

		// ========== EXEMPLO 3: Curso com decoradores diferentes ==========
		System.out.println("--- EXEMPLO 3: Curso Intensivo com 2 decoradores encadeados ---");
		Curso c3 = new CursoIntensivo();
		// Padrão Decorator: encadeia 2 decoradores
		// Cada um adiciona seu valor: 20 + 30 = 50
		c3.adicionarRecurso(
			new ForumExclusivo(      // Adiciona R$20
				new AulasAovivo()    // Adiciona R$30
			)
		);
		c3.iniciarCurso(c3);
		System.out.println("Valor total (base + recursos): 49.90 + 50 = 99.9\n");

		// ========== EXEMPLO 4: Decoradores independentes ==========
		System.out.println("--- EXEMPLO 4: Usando decoradores individualmente ---");
		System.out.println("Apenas Material Individual: " + new MaterialIndividual().somaRecursos());
		System.out.println("Apenas Aulas ao Vivo: " + new AulasAovivo().somaRecursos());
		System.out.println("Apenas Forum Exclusivo: " + new ForumExclusivo().somaRecursos());
		System.out.println("Apenas Material Complementar: " + new MaterialComplementar().somaRecursos());
		
		// ========== EXEMPLO 5: Composição flexível ==========
		System.out.println("\n--- EXEMPLO 5: Composição flexível de decoradores ---");
		System.out.println("Material + Forum: " + 
			new MaterialIndividual(new ForumExclusivo()).somaRecursos());
		System.out.println("Aulas + Material: " + 
			new AulasAovivo(new MaterialComplementar()).somaRecursos());
		System.out.println("Aulas + Forum + Material: " + 
			new AulasAovivo(new ForumExclusivo(new MaterialComplementar())).somaRecursos());
		
			}

}
