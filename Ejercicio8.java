import java.util.ArrayList;
import java.util.Scanner;

class Producto {
    String nombre;
    double precio;
    int cantidad;

    Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    double valorTotal() {
        return precio * cantidad;
    }

    @Override
    public String toString() {
        return nombre + " - Precio: $" + precio + " - Cantidad: " + cantidad;
    }
}

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Producto> inventario = new ArrayList<>();
        int opcion;

        do {
            System.out.println("\n=== SISTEMA DE INVENTARIO ===");
            System.out.println("1. Registrar producto");
            System.out.println("2. Mostrar productos");
            System.out.println("3. Calcular valor total");
            System.out.println("4. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    sc.nextLine(); // limpiar buffer
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Precio: ");
                    double precio = sc.nextDouble();
                    System.out.print("Cantidad: ");
                    int cantidad = sc.nextInt();
                    inventario.add(new Producto(nombre, precio, cantidad));
                    System.out.println("Producto agregado.");
                    break;
                case 2:
                    if (inventario.isEmpty()) System.out.println("No hay productos registrados.");
                    else inventario.forEach(System.out::println);
                    break;
                case 3:
                    double total = 0;
                    for (Producto p : inventario) total += p.valorTotal();
                    System.out.println("Valor total del inventario: $" + total);
                    break;
                case 4:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 4);

        sc.close();
    }
}
