
import java.util.Scanner;


public class NumeroMagico {

    public static int suma(int numero){
        int suma = 0;
        //no negativos, codigo malo xd
        while(numero>0) {   
            int datoSolo = numero % 10;         //12'3 / 10 = Residio (2), cociente(1) = baja el 3, (23) , (12) = resido (entero) = 3 porque vuelve a bajar, por ender es el ultimo digito siempre
            suma += datoSolo;
            numero /= 10; //se mueve la coma
        }
        return suma;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Numero: ");

        int numero = scanner.nextInt();

        while (numero > 9){
            numero = suma(numero);
        }
        System.out.print(numero == 1 ? "Es un numero magico" : "No es un numero magico");
        scanner.close();
    }
}
