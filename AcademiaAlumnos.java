import java.util.Scanner;
public class AcademiaAlumnos{
	public static void main(String[] args) {
	Scanner scanner = new Scanner(System.in);
	int FILAS = 3; 
	int COLUMNAS = 4;
	int TOTAL_ESTUDIANTES = 12; 
	int[][] alumnos = new int[FILAS][COLUMNAS];
	String[] niveles = {"Básico", "Medio", "Perfeccionamiento"};
	String[] idiomas = {"Inglés", "Francés", "Alemán", "Ruso"};
        
	System.out.println("--- Registro de " + TOTAL_ESTUDIANTES + " Alumnos por Nivel e Idioma ---");

	for (int i = 0; i < FILAS; i++) {
		for (int j = 0; j < COLUMNAS; j++) {
			alumnos[i][j] = 0;
		}
	}
	for (int k = 1; k <= TOTAL_ESTUDIANTES; k++) {
		int nivel = -1;
		int idioma = -1;
            
		System.out.println("\n--- Estudiante #" + k + " ---");
		System.out.print("Nivel (0=Básico, 1=Medio, 2=Perfeccionamiento): ");
		if (scanner.hasNextInt()) {
                nivel = scanner.nextInt();
		} else {
			scanner.next();
		}
            
		System.out.print("Idioma (0=Inglés, 1=Francés, 2=Alemán, 3=Ruso): "); // [cite: 49]
		if (scanner.hasNextInt()) {
			idioma = scanner.nextInt();
		} else {
			scanner.next();
		}
		scanner.nextLine();
		if (nivel >= 0 && nivel < FILAS && idioma >= 0 && idioma < COLUMNAS) {
                alumnos[nivel][idioma]++;
		} else {
			System.out.println("Opción de Nivel o Idioma no válida. Este estudiante se registrará de nuevo.");
			k--;
		}
	}
	System.out.println("\n--- Conteo Final de Alumnos ---");
	System.out.printf("%-15s", "Nivel \\ Idioma");
	for (String lang : idiomas) {
		System.out.printf("%-10s", lang);
	}
	System.out.println();
	for (int i = 0; i < FILAS; i++) {
		System.out.printf("%-15s", niveles[i]);
		for (int j = 0; j < COLUMNAS; j++) {
			System.out.printf("%-10d", alumnos[i][j]);
		}
		System.out.println();
	}	
	}
}