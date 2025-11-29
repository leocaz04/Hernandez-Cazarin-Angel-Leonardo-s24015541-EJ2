import java.util.Scanner;
public class TemperaturaTrimestral{
	public static void main(String[] args) {
	Scanner scanner = new Scanner(System.in);
	int NUM_PAISES = 4;
	int NUM_MESES = 3;
	String[] nombresPaises = new String[NUM_PAISES]; 
	double[][] temperaturas = new double[NUM_PAISES][NUM_MESES]; 
	double[] mediaTrimestral = new double[NUM_PAISES];
	System.out.println("--- Cálculo de Temperatura Media Trimestral (4 Países) ---");
	for (int i = 0; i < NUM_PAISES; i++) {
		System.out.print("\nIngrese nombre del país #" + (i + 1) + ": ");
		nombresPaises[i] = scanner.nextLine();
		double sumaTemp = 0.0;
		for (int j = 0; j < NUM_MESES; j++) {
			System.out.print("  Temperatura media mensual " + (j + 1) + ": ");
			if (scanner.hasNextDouble()) {
 				temperaturas[i][j] = scanner.nextDouble();
				sumaTemp += temperaturas[i][j];
			} else {
				System.out.println("Entrada inválida. Intente de nuevo.");
				scanner.next();
				j--;
			}
		}
		scanner.nextLine();
		mediaTrimestral[i] = sumaTemp / NUM_MESES;
	}
	System.out.println("\n--- Temperaturas Ingresadas ---");
	for (int i = 0; i < NUM_PAISES; i++) {
		System.out.print(nombresPaises[i] + ": "); // [cite: 71]
		for (int j = 0; j < NUM_MESES; j++) {
			System.out.printf("%.1f°C ", temperaturas[i][j]);
		}
		System.out.println();
	}
        
	System.out.println("\n--- Temperatura Media Trimestral ---");
	for (int i = 0; i < NUM_PAISES; i++) {
		System.out.printf("%s: %.2f°C\n", nombresPaises[i], mediaTrimestral[i]);
	}

	double maxMedia = -1.0;
	String paisMax = "";

	for (int i = 0; i < NUM_PAISES; i++) {
		if (mediaTrimestral[i] > maxMedia) {
			maxMedia = mediaTrimestral[i];
			paisMax = nombresPaises[i];
		}
	}
        
	System.out.println("\n-------------------------------------------");
	System.out.println("País con la temperatura media trimestral más alta: " + paisMax + " (" + maxMedia + "°C)");
	}
}