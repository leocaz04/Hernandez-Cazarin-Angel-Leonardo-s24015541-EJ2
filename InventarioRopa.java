import java.util.Scanner;
public class InventarioRopa{
	public static void main(String[] args) {
	Scanner scanner = new Scanner(System.in);
	int FILAS = 3;
	int COLUMNAS = 3;
        
	String[][] inventario = new String[FILAS][COLUMNAS];
	String[] nombresArticulos = {"Camisa", "Zapato", "Pantalón"};

	System.out.println("--- Registro de Artículos de Tienda de Ropa ---");
	for (int i = 0; i < FILAS; i++) {
		inventario[i][0] = nombresArticulos[i];
            
		System.out.println("\nIngresando características para: " + inventario[i][0]);

		System.out.print("  Talla: ");
		inventario[i][1] = scanner.nextLine();
		System.out.print("  Color: ");
		inventario[i][2] = scanner.nextLine();
	}
	System.out.println("\n--- Inventario Capturado ---");
	System.out.printf("%-15s | %-10s | %-10s\n", "Artículo", "Talla", "Color");
	System.out.println("----------------------------------------");

	for (int i = 0; i < FILAS; i++) {
		System.out.printf("%-15s | %-10s | %-10s\n", 
		inventario[i][0], 
		inventario[i][1], 
		inventario[i][2]);
	}
	}
}