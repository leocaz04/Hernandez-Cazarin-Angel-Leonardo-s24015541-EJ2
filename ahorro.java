import java.util.Scanner;
public class ahorro{
	public static void main(String[] args){
	double ahorro = 0;
	for(int mes = 1;mes<=12;mes++){
		ahorro=ahorro+500;
		ahorro=ahorro*1.09;
		System.out.println("En el mes " + mes + " se acumulo un ahorro de : "+ ahorro);
		}
	System.out.println("El total ahorrado es de: " + ahorro);
	}
}