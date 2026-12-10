package acciones;

import java.util.Scanner;
import estructuras.Inventario;

// Submenús de las categorías: cada uno agrupa las acciones que ya existían
public class Menus {

    public static void mantenimiento(Inventario inventario, Scanner teclado) {
        int op;
        do {
            System.out.println("\n---------- MANTENIMIENTO ----------");
            System.out.println("1. Mostrar.");
            System.out.println("2. Insertar.");
            System.out.println("3. Actualizar.");
            System.out.println("4. Agregar categoría.");
            System.out.println("5. Eliminar.");
            System.out.println("0. Volver.");
            op = Entrada.leerEnteroEnRango(teclado, "Elija qué acción realizará: ", 0, 5);
            switch (op) {
                case 1 -> Mostrar.ejecutar(inventario, teclado);
                case 2 -> Insertar.ejecutar(inventario, teclado);
                case 3 -> Actualizar.ejecutar(inventario, teclado);
                case 4 -> AgregarCategoria.ejecutar(inventario, teclado);
                case 5 -> Eliminar.ejecutar(inventario, teclado);
                default -> { }
            }
        } while (op != 0);
    }

    public static void atencionCliente(Inventario inventario, Scanner teclado) {
        int op;
        do {
            System.out.println("\n---------- ATENCIÓN AL CLIENTE ----------");
            System.out.println("1. Cola de pedidos.");
            System.out.println("0. Volver.");
            op = Entrada.leerEnteroEnRango(teclado, "Elija qué acción realizará: ", 0, 1);
            if (op == 1) {
                Pedidos.ejecutar(inventario, teclado);
            }
        } while (op != 0);
    }

    public static void reportes(Inventario inventario, Scanner teclado) {
        int op;
        do {
            System.out.println("\n---------- REPORTES ----------");
            System.out.println("1. Mostrar.");
            System.out.println("2. Ordenar.");
            System.out.println("3. Buscar.");
            System.out.println("0. Volver.");
            op = Entrada.leerEnteroEnRango(teclado, "Elija qué acción realizará: ", 0, 3);
            switch (op) {
                case 1 -> Mostrar.ejecutar(inventario, teclado);
                case 2 -> Ordenamiento.ejecutar(inventario, teclado);
                case 3 -> {
                    Buscar.ejecutar(inventario, teclado);
                    Entrada.pausa(teclado);
                }
                default -> { }
            }
        } while (op != 0);
    }
}
