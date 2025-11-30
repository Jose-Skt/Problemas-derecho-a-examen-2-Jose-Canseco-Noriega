import java.util.Scanner;
public class Ejercicio12{
	public static void main(String args[]){
	Scanner sc = new Scanner(System.in);	
	double[] ventas = new double[7];
	double prom=0, total=0;
	for(int a=0;a<7;a++){
	System.out.println("Ingrese la cantidad de dinero que ingreso el dia "+(a+1));
	ventas[a]=sc.nextDouble();
	total=total+ventas[a];
	}
	prom=total/7;
	System.out.println("La venta total de la semana fue: "+total +"\n Y la venta promedio fue "+prom );
}
}