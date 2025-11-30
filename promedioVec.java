import java.util.Scanner;
public class promedioVec{
	public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	double calificaciones[] =new double[6];
	double suma=0;
		for (int i=0;i<calificaciones.length;i++){
			System.out.println("Ingrese la calificacion del alumno " +(i+1)+ ": ");
			calificaciones[i]=sc.nextDouble();
			suma=suma+calificaciones[i];
		}
	double promedio=suma/calificaciones.length;
	System.out.println("Calificaciones de los alumnos");
		for(int i=0;i<calificaciones.length;i++){
			System.out.println("El estudiante " +(i+1)+ ": " + calificaciones[i]);
		}
	System.out.println("El promedio general es de: "+ promedio);
	sc.close();
	}
}