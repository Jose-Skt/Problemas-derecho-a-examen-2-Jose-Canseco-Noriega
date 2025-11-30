public class Ejercicio8{
	public static void main(String args[]){
	double inter=500;
	 for(int a=0;a<12;a++){
		inter=inter*1.09;
		System.out.println("Este es tu ahorro en el mes "+a+" : "+inter);
		inter=inter+500;
	}
}
}