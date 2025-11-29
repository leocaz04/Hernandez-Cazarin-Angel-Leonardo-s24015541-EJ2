import java.util.Scanner;
public class AtletasTiempos{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int NUM_ATLETAS = 5; 
        String[][] atletasData = new String[NUM_ATLETAS][3];
        double[] tiempos = new double[NUM_ATLETAS];
        int indiceMejor = -1;
        double mejorTiempo = Double.MAX_VALUE;

        System.out.println("--- Registro de Atletas y Tiempos de Control ---");
        for (int i = 0; i < NUM_ATLETAS; i++) {
            System.out.println("\n--- Atleta #" + (i + 1) + " ---");
            
            System.out.print("Nombre: ");
            atletasData[i][0] = scanner.nextLine();
            
            System.out.print("Apellido: ");
            atletasData[i][1] = scanner.nextLine();
            
            System.out.print("Especialidad (100 m, 200 m, etc.): ");
            atletasData[i][2] = scanner.nextLine();
            System.out.print("Tiempo registrado (segundos): ");
            while (!scanner.hasNextDouble()) {
                System.out.println("¡Error! Ingrese un valor numérico para el tiempo.");
                scanner.next();
                System.out.print("Tiempo registrado (segundos): ");
            }
            tiempos[i] = scanner.nextDouble(); // Almacenar directamente como double
            scanner.nextLine(); // Consumir el salto de línea
            

            if (tiempos[i] < mejorTiempo) {
                mejorTiempo = tiempos[i];
                indiceMejor = i;
            }
        }
        
        System.out.println("\n--- Tabla de Resultados ---");
        System.out.printf("%-10s | %-10s | %-15s | %-10s | %s\n", "Nombre", "Apellido", "Especialidad", "Tiempo (s)", "Resultado");
        System.out.println("-----------------------------------------------------------------------");

        for (int i = 0; i < NUM_ATLETAS; i++) {
            String resultado = (i == indiceMejor) ? "<< MEJOR TIEMPO" : "";
            System.out.printf("%-10s | %-10s | %-15s | %-10.2f | %s\n", 
                atletasData[i][0], 
                atletasData[i][1], 
                atletasData[i][2], 
                tiempos[i],
                resultado);
        }
        
        System.out.println("\nEl mejor tiempo (" + mejorTiempo + " segundos) fue logrado por: " + atletasData[indiceMejor][0] + " " + atletasData[indiceMejor][1] + "."); 
    }
}