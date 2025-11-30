import java.util.Scanner;
public class Ejercicio11{
	public static void main(String args[]){
	int[] num = new int[8];
	int busc=0, cont=0, con=0;
	Scanner sc = new Scanner(System.in);	
	for(int b=0;b<8;b++){
		System.out.println("Ingrese el numero que desee ("+(b+1)+")");
		num[b]=sc.nextInt();
	}
	System.out.println("Ingrese el numero que quiere buscar");
	busc = sc.nextInt();
	for(int a=0;a<8;a++){
		if (busc==num[a]){	
		cont++;
		con=num[a];
		break;
		}	
	}
	if (cont==1){	
		System.out.println("El numero " +con+ " si se encuentra");
		}else{
			System.out.println("No se encuentra tu numero");
		}
}
}