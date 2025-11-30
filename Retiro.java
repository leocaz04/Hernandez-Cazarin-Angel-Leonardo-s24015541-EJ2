import java.util.Scanner;
public class Retiro{
	public static void main(String args []){
	Scanner sc=new Scanner(System.in);
	double saldo=5200;
	char continuar='s';
		while(continuar == 's' || continuar == 'S'){
		System.out.println("Bienvenido");
		System.out.println("Saldo disponible "+ saldo);
		System.out.println("Cuanto desea retirar");
		double retiro=sc.nextDouble();
			if(retiro<=saldo){
				saldo=saldo-retiro;
					System.out.println("Retiro realizado su nuevo saldo es de :"+ saldo);
			}else{
				System.out.println("Saldo insuficiente");
			}
				System.out.println("¿Quisiera retirar mas dinero? (s/n):");
				continuar = sc.next().charAt(0);
			}
		System.out.println("Programa terminado hasta luego");
		sc.close();
	}
}