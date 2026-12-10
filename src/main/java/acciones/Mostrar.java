package acciones;

import java.util.Scanner;
import estructuras.Inventario;

public class Mostrar {
    public static void ejecutar(Inventario inventario, Scanner teclado) {
        inventario.mostrar("LISTA DE PRODUCTOS POR CATEGORÍA");
        Entrada.pausa(teclado);
    }
}
