import java.util.Scanner;
public class NombresWhile{
	public static void main(String[] args) {
	Scanner scanner = new Scanner(System.in);
	int contador = 1;	System.out.println("Ingrese 10 nombres");
	while (contador <= 10) {
		System.out.print("Ingrese el nombre de la persona #" + contador + ": ");
		String nombre = scanner.nextLine();
		System.out.println("Nombre registrado: " + nombre);
		contador++;
	}
        
	System.out.println("Registro de 10 nombres finalizado.");
	}
}