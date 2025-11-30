import java.util.Scanner;
public class Ejercicio7{
	public static void main(String args[]){
	Scanner sc = new Scanner(System.in);
	int num=0, tabla=0;
	 System.out.println("Dame un numero para mostrar la tabla de multiplicar");
	 num=sc.nextInt();
	 for(int b=1;b<11;b++){
		tabla=num*b;
		System.out.println(+num+"x"+b+"="+tabla);	
	}
}
}