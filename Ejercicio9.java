import java.util.Scanner;
public class Ejercicio9{
	public static void main(String args[]){
	double prom=0;
	Scanner sc= new Scanner(System.in);
	int c=0;
	int calf[];
	calf = new int[6];
		for(int a=0;a<6;a++){
		 System.out.println("Ingrese las calificaciones del alumno "+(a+1));
		 calf[a]= sc.nextInt();
		 c++;
		 }
		for(int b=0;b<6;b++){
		 prom=prom+calf[b];			
		}

		for(int d=0;d<6;d++){
		System.out.println("La calificacion del alumno " +(d+1)+ " son: "+calf[d]);
		}
	prom=prom/c;
	System.out.println("El promedio del grupo "+prom);
}
}	