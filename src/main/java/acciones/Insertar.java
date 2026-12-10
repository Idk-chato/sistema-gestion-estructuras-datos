package acciones;

import java.util.Scanner;
import estructuras.Inventario;
import modelo.Categoria;
import modelo.Nodo;

public class Insertar {
    public static void ejecutar(Inventario inventario, Scanner teclado) {
        System.out.println("\n---------- INSERTAR PRODUCTO ----------");
        if (inventario.categorias.estaVacia()) {
            System.out.println("No hay categorías registradas. Use primero 'Agregar categoría'.");
            return;
        }

        int codigo = pedirCodigoNuevo(inventario, teclado);
        String nombre = Entrada.leerTexto(teclado, "Ingrese el nombre: ");
        double precio = Entrada.leerDecimalNoNegativo(teclado, "Ingrese el precio: ");
        int stock = Entrada.leerEnteroNoNegativo(teclado, "Ingrese el stock: ");

        while (true) {
            Categoria categoria = inventario.categorias.buscar(codigo / 1000000);
            System.out.println("\nCategoría detectada: " + categoria.nombre + " (número inicial " + categoria.prefijo + ")");
            if (Entrada.confirmar(teclado, "¿Es correcta la categoría? (S/N): ")) {
                break;
            }
            System.out.println("Cambie el código para corregir la categoría (los demás datos se conservan).");
            codigo = pedirCodigoNuevo(inventario, teclado);
        }

        inventario.agregarProducto(new Nodo(codigo, nombre, precio, stock));
        System.out.println("Producto registrado correctamente.");
    }

    // Valida al momento: 8 dígitos, categoría existente y código no duplicado
    private static int pedirCodigoNuevo(Inventario inventario, Scanner teclado) {
        while (true) {
            int codigo = Entrada.leerCodigo(teclado, "Ingrese el código: ");
            int prefijo = codigo / 1000000;

            if (!inventario.categorias.existe(prefijo)) {
                System.out.printf("[ERROR]: el número inicial %02d no pertenece a ninguna categoría.%n", prefijo);
                System.out.println("Categorías disponibles: " + inventario.categorias.resumen());
                System.out.println("Ingrese otro código o use 'Agregar categoría' para crearla.");
                continue;
            }
            if (inventario.buscarProducto(codigo) != null) {
                System.out.println("[ERROR]: ID ya existente o duplicada. Ingrese otro código para continuar.");
                continue;
            }
            return codigo;
        }
    }
}
