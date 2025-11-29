import java.util.Scanner;
public class BusquedaVector{
	public static void main(String[] args) {
	Scanner scanner = new Scanner(System.in);
	int NUM_ELEMENTOS = 8;
	int[] vector = new int[NUM_ELEMENTOS];
	int numBuscar;
	boolean existe = false;
	System.out.println("--- Captura de " + NUM_ELEMENTOS + " Números ---");
	for (int i = 0; i < NUM_ELEMENTOS; i++) {
		System.out.print("Ingrese número #" + (i + 1) + ": ");
		if (!scanner.hasNextInt()) {
			System.out.println("Entrada inválida. Intente de nuevo.");
			scanner.next();
			i--;
		} else {
			vector[i] = scanner.nextInt();
		}
	}
	scanner.nextLine();
	System.out.print("\nIntroduzca el número a buscar: ");
	while (!scanner.hasNextInt()) {
		System.out.println("Entrada inválida. Por favor, ingrese un entero.");
		scanner.next();
	}
	numBuscar = scanner.nextInt();
	for (int num : vector) {
		if (num == numBuscar) {
			existe = true;
			break;
		}
	}

	if (existe) {
	System.out.println("El número " + numBuscar + " SÍ existe dentro del arreglo.");
	} else {
		System.out.println("El número " + numBuscar + " NO existe dentro del arreglo.");
	}
	}
}