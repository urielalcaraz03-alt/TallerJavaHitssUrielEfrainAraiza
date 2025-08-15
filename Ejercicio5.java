package Ciclos;
import java.util.Scanner;
public class Ejercicio5 {
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
        double totalVentas = 0;
        int opcion;

        do {
            // Menú
            System.out.println("\n=== MENÚ DEL CAJERO ===");
            System.out.println("1. Registrar un pedido");
            System.out.println("2. Mostrar total de ventas");
            System.out.println("3. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingresa el precio del pedido: $");
                    double precio = sc.nextDouble();

                    if (precio > 0) {
                        totalVentas += precio;
                        System.out.println("Pedido registrado con éxito.");
                    } else {
                        System.out.println("El precio debe ser positivo.");
                    }
                    break;

                case 2:
                    System.out.printf("Total de ventas: $%.2f%n", totalVentas);
                    break;

                case 3:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida, intenta de nuevo.");
                    break;
            }

        } while (opcion != 3);

        sc.close();
    }
}