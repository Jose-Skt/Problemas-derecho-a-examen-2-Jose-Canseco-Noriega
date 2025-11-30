import java.util.Scanner;

public class Ejercicio13{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[][] alumnos = new int[3][4];
        System.out.println("Registro de 12 estudiantes.");
        System.out.println("Niveles: 0=Básico, 1=Medio, 2=Perfeccionamiento");
        System.out.println("Idiomas: 0=Inglés, 1=Francés, 2=Alemán, 3=Ruso\n");

        for (int i = 1; i <= 12; i++) {
            System.out.println("Estudiante " + i + ":");

            System.out.print("Ingrese el nivel (0-2): ");
            int nivel = sc.nextInt();

            if (nivel < 0 || nivel > 2) {
                System.out.println("Nivel inválido. Se registrará como nivel 0.");
                nivel = 0;
            }

            System.out.print("Ingrese el idioma (0-3): ");
            int idioma = sc.nextInt();

            if (idioma < 0 || idioma > 3) {
                System.out.println("Idioma inválido. Se registrará como idioma 0.");
                idioma = 0;
            }

            alumnos[nivel][idioma]++;
            System.out.println();
        }
        for (int i = 0; i < alumnos.length; i++) {
            for (int j = 0; j < alumnos[i].length; j++) {
                System.out.print(alumnos[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
