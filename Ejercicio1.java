import java.util.Scanner;
public class Ejercicio1{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		String nombres[];
		nombres = new String[10];
		int a=0, b=0;
		while (a<10) {
			System.out.println("Introduce un nombre");
			nombres[a]= sc.nextLine();
		a++;
		}
		
		while (b<10){
			System.out.println("Este es tu nombre numero "+(b+1));
			System.out.println(nombres[b]);
			b++;
		}
	}
}

			