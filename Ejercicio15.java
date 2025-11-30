import java.util.Scanner;
public class TemperaturasPaises {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] pais = new String[4];      
        double[][] temp = new double[4][3]; 
        double[] promedio = new double[4]; 
        System.out.println("Registro de temperaturas de 4 países");

        for (int i = 0; i < 4; i++) {
            System.out.print("Nombre del país " + (i + 1) + ": ");
            pais[i] = sc.nextLine();
            System.out.println("Ingrese sus 3 temperaturas mensuales:");

            for (int j = 0; j < 3; j++) {
                System.out.print("Mes " + (j + 1) + ": ");
                temp[i][j] = sc.nextDouble();
            }
        }
        System.out.println("Temperaturas ingresadas:");
        for (int i = 0; i < 4; i++) {
            System.out.print(pais[i] + ": ");
            for (int j = 0; j < 3; j++) {
                System.out.print(temp[i][j] + "  ");
            }
        }
        for (int i = 0; i < 4; i++) {
            promedio[i] = (temp[i][0] + temp[i][1] + temp[i][2]) / 3;
        }
        System.out.println("Temperatura media trimestral:");
        for (int i = 0; i < 4; i++) {
            System.out.println(pais[i] + ": " + promedio[i]);
        }
        double max = promedio[0];
        String paisMax = pais[0];
        for (int i = 1; i < 4; i++) {
            if (promedio[i] > max) {
                max = promedio[i];
                paisMax = pais[i];
            }
        }

        System.out.println("\nEl país con mayor temperatura media trimestral es:");
        System.out.println(paisMax + " con " + max);
    }
}