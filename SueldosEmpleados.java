import java.util.Scanner;
public class SueldosEmpleados{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int NUM_EMPLEADOS = 4;
	int NUM_MESES = 3;
        String[] nombres = new String[NUM_EMPLEADOS];
        double[][] sueldosMensuales = new double[NUM_EMPLEADOS][NUM_MESES];
        double[] ingresoAcumulado = new double[NUM_EMPLEADOS];
        double totalPagadoGlobal = 0.0;
        System.out.println("--- Carga de Información de Sueldos (4 Empleados, 3 Meses) ---");
        for (int i = 0; i < NUM_EMPLEADOS; i++) {
            System.out.println("\n--- Empleado #" + (i + 1) + " ---");
            System.out.print("Nombre: ");
            nombres[i] = scanner.nextLine();
            
            double acumulado = 0.0;
            for (int j = 0; j < NUM_MESES; j++) {
                System.out.print("Sueldo del Mes " + (j + 1) + ": $");
                if (scanner.hasNextDouble()) {
                    sueldosMensuales[i][j] = scanner.nextDouble();
                    acumulado += sueldosMensuales[i][j];
                } else {
                    System.out.println("Entrada inválida. Intente de nuevo.");
                    scanner.next();
                    j--; // Repetir el ciclo
                }
            }
            scanner.nextLine(); // Consumir el salto de línea
            ingresoAcumulado[i] = acumulado;
            totalPagadoGlobal += acumulado;
        }
        System.out.println("\n--- Reporte de Ingresos ---");
        for (int i = 0; i < NUM_EMPLEADOS; i++) {
            System.out.printf("Ingreso Acumulado de %s: $%.2f\n", nombres[i], ingresoAcumulado[i]);
        }
        System.out.println("\n--------------------------------------------------");
        System.out.printf("Total pagado en sueldos a todos los empleados (3 meses): $%.2f\n", totalPagadoGlobal);
        double maxIngreso = -1.0;
        String nombreMayorIngreso = "";
        
        for (int i = 0; i < NUM_EMPLEADOS; i++) {
            if (ingresoAcumulado[i] > maxIngreso) {
                maxIngreso = ingresoAcumulado[i];
                nombreMayorIngreso = nombres[i];
            }
        }

        System.out.println("El empleado con el mayor ingreso acumulado es: " + nombreMayorIngreso + " con $" + maxIngreso); // [cite: 61]
    }
}