import java.util.Scanner;
public class Ejercicio6{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		int calf=0, ap=0, r=0;
		double prom=0;
		for(int b=1;b<6;b++){
			System.out.println("Dame la calificacion del alumno " +b);
			calf= sc.nextInt();
				if (calf>=6)
				{
				ap++;
					}else{
					r++;
					}
			prom=prom+calf;
		}
		prom=prom/5;
		System.out.println("El numero de aprobados fue " +ap+"\nEl numero de reprobados fue " +r+ "\nEl promedio fue: "+prom);
}
}