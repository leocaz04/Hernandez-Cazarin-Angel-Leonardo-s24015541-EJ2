import java.util.Scanner;
public class calificacion6{
	public static void main(String[] args){
	Scanner sc = new Scanner(System.in);
	int aprobados=0;
	int reprobados=0;
	double suma=0.0;
		for(int i=1;i<=5;i++){
			System.out.println("Ingresa la calificacion del alumno " +i+ ": ");
		double cal=sc.nextDouble();
		suma=suma+cal;
			if(cal>=6){
				aprobados++;
			}else {
				reprobados++;
			}
		}
	double prom = suma/5;
	System.out.println("El total de alumnos aprobados es : " + aprobados);
	System.out.println("El total de alumnos reprobados es : " + reprobados);
	System.out.println("El promedio de todos es : " + prom);
	}
}