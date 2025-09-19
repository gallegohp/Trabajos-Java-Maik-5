import java.util.Scanner;
import java.util.ArrayList;

public class repetiddos {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("cuantos numeros vas a meter?");
        int n = scanner.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.println("pon el numero:");
            arr[i] = scanner.nextInt();
        }

        ArrayList<Integer> nuevo = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (!nuevo.contains(arr[i])) {
                nuevo.add(arr[i]);
            }
        }

        System.out.println("sin repetidos:");
        for (int i = 0; i < nuevo.size(); i++) {
            System.out.print(nuevo.get(i) + " ");
        }

        scanner.close();
    }
}