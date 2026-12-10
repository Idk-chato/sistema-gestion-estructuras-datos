package acciones;

import java.util.Scanner;
import estructuras.Inventario;

public class Ordenamiento {
    public static void ejecutar(Inventario inventario, Scanner teclado) {
        System.out.println("\n---------- ORDENAR PRODUCTOS ----------");
        if (inventario.lista.contar() == 0) {
            System.out.println("No hay productos en la tabla.");
            return;
        }

        System.out.println("Se agrupa por categoría y dentro de cada una se ordena por código:");
        System.out.println("1. Orden Ascendente");
        System.out.println("2. Orden Descendente");
        int opcion = Entrada.leerEnteroEnRango(teclado, "Seleccione una opción: ", 1, 2);

        boolean ascendente = (opcion == 1);
        inventario.lista.ordenar(ascendente);
        inventario.mostrar("PRODUCTOS ORDENADOS POR CATEGORÍA (" + (ascendente ? "ascendente" : "descendente") + ")");
        Entrada.pausa(teclado);
    }
}
