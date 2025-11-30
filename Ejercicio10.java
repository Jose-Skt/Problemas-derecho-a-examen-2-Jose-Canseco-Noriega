import java.util.Scanner;
public class Ejercicio10{
	public static void main(String args[]){
	Scanner sc = new Scanner(System.in);
	 int num[];
	 num = new int[10];
	 for(int a=0;a<10;a++){
		System.out.println("Introduce un numero");
		num[a]=sc.nextInt();
		}
	 for(int b=9;b>=0;b--){
		System.out.println(num[b]);
		}
}
}
