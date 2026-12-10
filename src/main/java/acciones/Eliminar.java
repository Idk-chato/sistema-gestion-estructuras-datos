package acciones;

import java.util.Scanner;
import estructuras.Inventario;
import modelo.Categoria;
import modelo.Nodo;

public class Eliminar {
    public static void ejecutar(Inventario inventario, Scanner teclado) {
        System.out.println("\n---------- ELIMINAR ----------");
        System.out.println("1. Eliminar producto");
        System.out.println("2. Eliminar categoría");
        System.out.println("0. Volver");
        int opcion = Entrada.leerEnteroEnRango(teclado, "Elija una opción: ", 0, 2);

        if (opcion == 1) {
            eliminarProducto(inventario, teclado);
        } else if (opcion == 2) {
            eliminarCategoria(inventario, teclado);
        }
    }

    private static void eliminarProducto(Inventario inventario, Scanner teclado) {
        System.out.println("\n--- ELIMINAR PRODUCTO ---");
        int codigo = Entrada.leerCodigo(teclado, "Ingrese el código del producto a eliminar: ");
        Nodo producto = inventario.buscarProducto(codigo);
        if (producto == null) {
            System.out.println("Producto no encontrado para eliminar.");
            return;
        }
        inventario.eliminarProducto(codigo);
        System.out.println("Producto eliminado correctamente.");
    }

    private static void eliminarCategoria(Inventario inventario, Scanner teclado) {
        System.out.println("\n--- ELIMINAR CATEGORÍA ---");
        if (inventario.categorias.estaVacia()) {
            System.out.println("No hay categorías registradas.");
            return;
        }
        inventario.categorias.mostrar();
        int prefijo = Entrada.leerEntero(teclado, "Ingrese el número inicial de la categoría a eliminar: ");
        Categoria categoria = inventario.categorias.buscar(prefijo);
        if (categoria == null) {
            System.out.println("Categoría no encontrada.");
            return;
        }

        int cantidad = inventario.lista.contarPorPrefijo(prefijo);
        if (cantidad > 0) {
            System.out.println("La categoría '" + categoria.nombre + "' tiene " + cantidad + " producto(s).");
            if (!Entrada.confirmar(teclado, "¿Eliminarla junto con sus productos? (S/N): ")) {
                System.out.println("Eliminación cancelada.");
                return;
            }
        }
        int eliminados = inventario.eliminarCategoria(prefijo);
        System.out.println("Categoría '" + categoria.nombre + "' eliminada. Productos eliminados: " + eliminados);
    }
}
