import java.util.Scanner;

public class Ejercicio4{
    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        double saldo = 5000.00;
        String continuar = "si";
        while (continuar=="si") {
            System.out.println(" CAJERO AUTOMATICO");
            System.out.println("Saldo disponible: " + saldo);
            System.out.print("Ingrese el monto a retirar: ");
            double retiro = sc.nextDouble();

            if (retiro <= 0) {
                System.out.println("Monto invalido.");
            }
            else if (retiro > saldo) {
                System.out.println("Saldo insuficiente.");
            } 
            else {
                saldo -= retiro;
                System.out.println("Retiro exitoso. Su saldo actual es: " + saldo);
            }

            System.out.println("¿Desea realizar otro retiro? (si/no): ");
            continuar = sc.next();
        }

        System.out.println("Aqui acabo la transaccion gracias");
    }
}