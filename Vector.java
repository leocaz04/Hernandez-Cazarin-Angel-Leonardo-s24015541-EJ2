import java.util.Scanner;
public class Vector{
	public static void main(String[] args) {
	Scanner scanner = new Scanner(System.in);
	int NUM_ELEMENTOS = 10;
	int[] vector = new int[NUM_ELEMENTOS];
	System.out.println("--- Captura de 10 Números ---");
	for (int i = 0; i < NUM_ELEMENTOS; i++) {
		System.out.print("Ingrese número " + (i + 1) + ": ");
		if (!scanner.hasNextInt()) {
			System.out.println("Entrada inválida. Intente de nuevo.");
			scanner.next();
			i--;
		} else {
			vector[i] = scanner.nextInt();
		}
	}
	scanner.nextLine();
	System.out.println("\n--- Números en Orden Inverso ---");
	for (int i = NUM_ELEMENTOS - 1; i >= 0; i--) {
		System.out.println(vector[i]);
	}
	}
}