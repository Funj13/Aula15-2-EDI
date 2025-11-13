import java.util.Random;
import java.util.Stack;

public class ex1 {
	public static void main(String[] args) {
		Random rand = new Random();

		Stack<Integer> s1 = new Stack<>();
		Stack<Integer> s2 = new Stack<>();
		Stack<Integer> s3 = new Stack<>();

		
		System.out.println("Fase 1: Sorteando 100 números de 1 a 9 e distribuindo nas pilhas...");
		for (int i = 0; i < 100; i++) {
			int n = rand.nextInt(9) + 1; // 1..9
			if (n >= 1 && n <= 3) {
				s1.push(n);
			} else if (n >= 4 && n <= 6) {
				s2.push(n);
			} else { // 7..9
				s3.push(n);
			}
		}

		System.out.println();
		System.out.println("Pilhas após Fase 1:");
		printStacks(s1, s2, s3);

	
		System.out.println();
		System.out.println("Fase 2: Movimentando topos entre pilhas (máx 100 sorteios)...");

		boolean endedBecauseEmpty = false;
		int endedEmptyPile = -1;
		int moves = 0;

		for (moves = 0; moves < 100; moves++) {
			int chosen = rand.nextInt(3) + 1; // 1..3

			Stack<Integer> target, otherA, otherB;
			int otherAIdx = -1, otherBIdx = -1;

			if (chosen == 1) {
				target = s1; otherA = s2; otherB = s3; otherAIdx = 2; otherBIdx = 3;
			} else if (chosen == 2) {
				target = s2; otherA = s1; otherB = s3; otherAIdx = 1; otherBIdx = 3;
			} else {
				target = s3; otherA = s1; otherB = s2; otherAIdx = 1; otherBIdx = 2;
			}

		
			if (otherA.isEmpty()) {
				endedBecauseEmpty = true;
				endedEmptyPile = otherAIdx;
				break;
			}
			if (otherB.isEmpty()) {
				endedBecauseEmpty = true;
				endedEmptyPile = otherBIdx;
				break;
			}

			int valA = otherA.pop();
			int valB = otherB.pop();

			System.out.println("\nSorteado: " + chosen);
			System.out.println("Empilhando os números " + valA + " e " + valB + " na pilha " + chosen);

		
			target.push(valA);
			target.push(valB);

			printStacks(s1, s2, s3);

			if (s1.isEmpty()) { endedBecauseEmpty = true; endedEmptyPile = 1; break; }
			if (s2.isEmpty()) { endedBecauseEmpty = true; endedEmptyPile = 2; break; }
			if (s3.isEmpty()) { endedBecauseEmpty = true; endedEmptyPile = 3; break; }
		}

		System.out.println();
		if (endedBecauseEmpty) {
			System.out.println("O programa foi encerrado porque a pilha " + endedEmptyPile + " está vazia");
		} else if (moves >= 100) {
			System.out.println("O programa foi encerrado porque foram sorteados 100 números na Fase 2");
		}

		System.out.println();
		System.out.println("Pilha final:");
		printStacks(s1, s2, s3);
	}

	private static void printStacks(Stack<Integer> s1, Stack<Integer> s2, Stack<Integer> s3) {
	
		System.out.println("Pilha 1:");
		printSingleStack(s1);
		System.out.println();
		System.out.println("Pilha 2:");
		printSingleStack(s2);
		System.out.println();
		System.out.println("Pilha 3:");
		printSingleStack(s3);
	}

	private static void printSingleStack(Stack<Integer> s) {
		if (s.isEmpty()) {
			System.out.println("(vazia)");
			return;
		}
	
		for (int i = s.size() - 1; i >= 0; i--) {
			System.out.println(s.get(i));
		}
	}
}
