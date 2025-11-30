import java.util.Scanner;

public class Ejercicio3{
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        int opcion;
        double adeudo = 1000;
        String continuar = "si";

        while (continuar==("si")) {

            System.out.println("CAJERO AUTOMÁTICO");
            System.out.println("1. Consulta de adeudo");
            System.out.println("2. Pago del mes");
            System.out.println("3. Pago total de adeudo");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Tu adeudo actual es de: " + adeudo);
                    break;

                case 2:
                    System.out.println("Monto del mes: 1000.00");
                    System.out.print("Ingresa cantidad a pagar: ");
                    double pago = sc.nextDouble();

                    if (pago <= 0) {
                        System.out.println("Pago inválido.");
                    } else if (pago > adeudo) {
                        System.out.println("El pago excede el adeudo.");
                    } else {
                        adeudo -= pago;
                        System.out.println("Pago registrado. Adeudo restante: " + adeudo);
                    }
                    break;

                case 3:
                    System.out.println("\nPago total de adeudo: " + adeudo);
                    System.out.print("Confirma el pago total 1 = si o 2 = no : ");
                    int conf = sc.nextInt();

                    if (conf == 1) {
                        adeudo = 0;
                        System.out.println("Todo liquidado");
                    } else {
                        System.out.println("Operación cancelada.");
                    }
                    break;

                case 4:
                    System.out.println("Aqui acabo la transaccion gracias");
                    return;

                default:
                    System.out.println("Opción inválida.");
            }

            System.out.print("¿Deseas realizar otro servicio? (si/no): ");
            continuar = sc.next();
        }

        System.out.println("Aqui acabo la transaccion gracias");
    }
}