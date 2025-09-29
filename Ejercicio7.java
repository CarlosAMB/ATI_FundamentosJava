import java.util.Random;
import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int numeroSecreto = rand.nextInt(100) + 1;
        int intento, contador = 0;

        System.out.println("Adivina el número entre 1 y 100.");
        do {
            System.out.print("Tu intento: ");
            intento = sc.nextInt();
            contador++;

            if (intento > numeroSecreto) System.out.println("Demasiado alto.");
            else if (intento < numeroSecreto) System.out.println("Demasiado bajo.");
            else System.out.println("¡Felicidades! Lo lograste en " + contador + " intentos.");
        } while (intento != numeroSecreto);

        sc.close();
    }
}
