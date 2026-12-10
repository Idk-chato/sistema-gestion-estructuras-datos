package acciones;

import java.util.Scanner;
import estructuras.Inventario;
import modelo.Categoria;

public class AgregarCategoria {
    public static void ejecutar(Inventario inventario, Scanner teclado) {
        System.out.println("\n---------- AGREGAR CATEGORÍA ----------");
        inventario.categorias.mostrar();
        System.out.println();

        int prefijo;
        while (true) {
            prefijo = Entrada.leerEntero(teclado, "Ingrese el número inicial de la nueva categoría (10 a 99, 0 para cancelar): ");
            if (prefijo == 0) {
                System.out.println("Operación cancelada.");
                return;
            }
            if (prefijo < 10 || prefijo > 99) {
                System.out.println("Error: el número inicial debe tener 2 dígitos (10 a 99).");
                continue;
            }
            if (inventario.categorias.existe(prefijo)) {
                System.out.println("[ERROR]: el número inicial " + prefijo + " ya pertenece a otra categoría.");
                System.out.println("Números iniciales libres recomendados: " + inventario.categorias.sugerenciasTexto());
                continue;
            }
            break;
        }

        String nombre;
        while (true) {
            nombre = Entrada.leerTexto(teclado, "Ingrese el nombre de la categoría: ");
            if (!inventario.categorias.existeNombre(nombre)) {
                break;
            }
            System.out.println("[ERROR]: ya existe una categoría con ese nombre.");
        }

        inventario.categorias.agregar(new Categoria(prefijo, nombre));
        System.out.println("Categoría '" + nombre + "' agregada con el número inicial " + prefijo + ".");
    }
}
