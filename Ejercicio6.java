import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Número de estudiantes: ");
        int n = sc.nextInt();
        double[] notas = new double[n];
        double suma = 0, max = Double.MIN_VALUE, min = Double.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            System.out.print("Nota del estudiante " + (i+1) + ": ");
            notas[i] = sc.nextDouble();
            suma += notas[i];
            if (notas[i] > max) max = notas[i];
            if (notas[i] < min) min = notas[i];
        }

        System.out.println("Promedio: " + (suma / n));
        System.out.println("Nota más alta: " + max);
        System.out.println("Nota más baja: " + min);
        sc.close();
    }
}
