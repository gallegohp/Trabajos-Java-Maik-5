import java.util.Scanner;

public class notas {

    public static void main(String[] args) {
        Scanner escanner = new Scanner(System.in);

        System.out.println("cuantas notas vas a poner?");
        int n = escanner.nextInt();

        double[] array = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.println("pon la nota:");
            array[i] = escanner.nextDouble();
        }

        double suma = 0;
        for (int i = 0; i < n; i++) {
            suma = suma + array[i];
        }
        double prom = suma / n;

        double mayor = array[0];
        for (int i = 0; i < n; i++) {
            if (array[i] > mayor) {
                mayor = array[i];
            }
        }

        double menor = array[0];
        for (int i = 0; i < n; i++) {
            if (array[i] < menor) {
                menor = array[i];
            }
        }

        System.out.println("el promedio es: " + prom);
        System.out.println("la nota mas alta es: " + mayor);
        System.out.println("la nota mas baja es: " + menor);
        escanner.close();
    }

}