package run;

import models.Producto;
import models.Venta;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Producto[] productos = List.of(
                new Producto("P001", "Laptop", 1200.00, 10),
                new Producto("P002", "Smartphone", 800.00, 15),
                new Producto("P003", "Tablet", 500.00, 20)
        ).toArray(new Producto[0]);

        Venta venta = new Venta(productos);

        int opcion = 0;

        do {
            System.out.println("\nSISTEMA DE VENTAS");
            System.out.println("1. Mostrar lista de productos");
            System.out.println("2. Vender un producto");
            System.out.println("3. Ver Carrito de compra");
            System.out.println("4. Calcular total a pagar");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            // Validación para evitar errores si el usuario ingresa texto
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();

                switch (opcion) {
                    case 1:
                        System.out.println("\n--- INVENTARIO ---");
                        // Recorremos el arreglo para mostrar todos los productos
                        venta.mostrarProductos();
                        break;

                    case 2:
                        System.out.print("Ingrese el código del producto (Ej: A01): ");
                        String codigoBuscado = scanner.next();

                        System.out.print("Ingrese la cantidad a vender: ");
                        int cantidad = scanner.nextInt();

                        venta.procesarVenta(codigoBuscado, cantidad);
                        break;

                    case 3:
                        venta.mostrarCarrito();
                        break;

                    case 4:
                        venta.mostrarTotal();
                        break;

                    case 5:
                        System.out.println("Gracias por su compra. ¡Hasta luego!");
                        break;

                    default:
                        System.out.println("Opción no válida.");
                }
            } else {
                System.out.println("Error: Debe ingresar un número.");
                scanner.next(); // Limpia la entrada para que el menú no se cicle
            }

        } while (opcion != 4);

        scanner.close();
    }
}
