import java.util.Scanner;
public class VentaSemanal{
	public static void main(String[] args) {
	Scanner scanner = new Scanner(System.in);
	int NUM_DIAS = 7;
	double[] ventasDiarias = new double[NUM_DIAS];
	String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
	double ventaTotal = 0.0; 
	double mayorVenta = -1.0;
	String diaMayorVenta = "";
	System.out.println("--- Registro de Ventas Diarias de la Semana ---");
	for (int i = 0; i < NUM_DIAS; i++) {
		System.out.print("Ingrese la venta del " + dias[i] + ": $");
		if (!scanner.hasNextDouble()) {
			System.out.println("Entrada inválida. Intente de nuevo.");
			scanner.next();
			i--;
		} else {
			double venta = scanner.nextDouble();
			ventasDiarias[i] = venta;
			ventaTotal += venta; 
			if (venta > mayorVenta) {
				mayorVenta = venta;
				diaMayorVenta = dias[i]; // Día con mayor venta [cite: 47]
			}
		}
	}
	scanner.nextLine();
	System.out.println("\n--- Reporte Semanal ---");
	System.out.printf("Venta total de la semana: $%.2f\n", ventaTotal);
	System.out.println("El día con mayor venta fue el " + diaMayorVenta + " con $" + mayorVenta);
	}
}