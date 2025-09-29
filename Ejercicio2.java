import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        
        do {
            System.out.println("\n=== CALCULADORA ===");
            System.out.println("1. Suma");
            System.out.println("2. Resta");
            System.out.println("3. Multiplicación");
            System.out.println("4. División");
            System.out.println("5. Potencia");
            System.out.println("6. Raíz Cuadrada");
            System.out.println("7. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            double a, b;
            switch (opcion) {
                case 1:
                    System.out.print("Número 1: "); a = sc.nextDouble();
                    System.out.print("Número 2: "); b = sc.nextDouble();
                    System.out.println("Resultado: " + (a + b));
                    break;
                case 2:
                    System.out.print("Número 1: "); a = sc.nextDouble();
                    System.out.print("Número 2: "); b = sc.nextDouble();
                    System.out.println("Resultado: " + (a - b));
                    break;
                case 3:
                    System.out.print("Número 1: "); a = sc.nextDouble();
                    System.out.print("Número 2: "); b = sc.nextDouble();
                    System.out.println("Resultado: " + (a * b));
                    break;
                case 4:
                    System.out.print("Número 1: "); a = sc.nextDouble();
                    System.out.print("Número 2: "); b = sc.nextDouble();
                    if (b != 0) System.out.println("Resultado: " + (a / b));
                    else System.out.println("Error: no se puede dividir entre 0.");
                    break;
                case 5:
                    System.out.print("Base: "); a = sc.nextDouble();
                    System.out.print("Exponente: "); b = sc.nextDouble();
                    System.out.println("Resultado: " + Math.pow(a, b));
                    break;
                case 6:
                    System.out.print("Número: "); a = sc.nextDouble();
                    if (a >= 0) System.out.println("Resultado: " + Math.sqrt(a));
                    else System.out.println("Error: no existe raíz de negativos.");
                    break;
                case 7:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 7);

        sc.close();
    }
}
