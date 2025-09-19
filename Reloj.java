import java.util.Scanner;

public class Reloj {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("cuantos segundos: ");
        int segundosUsuario = scanner.nextInt();

        int hora = segundosUsuario/3600;
        int restoDeSegundos = segundosUsuario % 3600;
        int minutos = restoDeSegundos / 60;
        int segundos = restoDeSegundos %60; //osea los segudos
        String texto = String.format("%02d:%02d:%02d", hora, minutos, segundos);
        System.out.println(texto);



        scanner.close();
    }
}
