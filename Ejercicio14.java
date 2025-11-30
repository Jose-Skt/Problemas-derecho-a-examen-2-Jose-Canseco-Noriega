import java.util.Scanner;

public class SueldosEmpleados {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] empleados = new String[4];
        double[][] sueldos = new double[4][3]; 
        double[] acumulado = new double[4];
        System.out.println("=== Carga de empleados y sueldos ===");
        
        for (int i = 0; i < 4; i++) {
            System.out.print("Ingrese nombre del empleado " + (i + 1) + ": ");
            empleados[i] = sc.next();

            System.out.println("Ingrese los 3 sueldos de los últimos meses:");

            for (int j = 0; j < 3; j++) {
                System.out.print("Mes " + (j + 1) + ": ");
                sueldos[i][j] = sc.nextDouble();
            }

        }
        for (int i = 0; i < 4; i++) {
            acumulado[i] = sueldos[i][0] + sueldos[i][1] + sueldos[i][2];
        }
        double totalGeneral=0;
        for (int i = 0; i < 4; i++) {
            totalGeneral += acumulado[i];
        }
        double mayor = acumulado[0];
        String empleadoMayor = empleados[0];

        for (int i = 1; i < 4; i++) {
            if (acumulado[i] > mayor) {
                mayor = acumulado[i];
                empleadoMayor = empleados[i];
            }
        }
        System.out.println("\n=== Resultado de Ingresos ===");
        for (int i = 0; i < 4; i++) {
            System.out.println(empleados[i] + " acumulo: " + acumulado[i]);
        }

        System.out.println("\nTotal pagado en sueldos a todos los empleados: " + totalGeneral);
        System.out.println("Empleado con mayor ingreso acumulado: " + empleadoMayor +
                           " con " + mayor);
    }
}