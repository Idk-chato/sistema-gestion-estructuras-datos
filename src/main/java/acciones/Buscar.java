package acciones;

import java.util.Scanner;
import estructuras.Inventario;
import modelo.Categoria;
import modelo.Nodo;

public class Buscar {
    public static void ejecutar(Inventario inventario, Scanner teclado) {
        System.out.println("\n---------- BUSCAR PRODUCTO ----------");
        int codigo = Entrada.leerCodigo(teclado, "Ingrese el código del producto a buscar: ");

        Nodo producto = inventario.buscarProducto(codigo);
        if (producto == null) {
            System.out.println("Producto no encontrado.");
            return;
        }
        Categoria categoria = inventario.categorias.buscar(producto.getPrefijo());
        System.out.println("Producto encontrado:");
        System.out.printf("Código: %08d%n", producto.codigo);
        System.out.println("Categoría: " + (categoria != null ? categoria.nombre : "-"));
        System.out.println("Nombre: " + producto.nombre);
        System.out.printf("Precio: S/ %.2f%n", producto.precio);
        System.out.println("Stock: " + producto.stock);
    }
}
