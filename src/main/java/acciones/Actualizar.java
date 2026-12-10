package acciones;

import java.util.Scanner;
import estructuras.Inventario;
import modelo.Categoria;
import modelo.Nodo;

public class Actualizar {
    public static void ejecutar(Inventario inventario, Scanner teclado) {
        System.out.println("\n---------- ACTUALIZAR ----------");
        System.out.println("1. Actualizar producto");
        System.out.println("2. Actualizar categoría");
        System.out.println("0. Volver");
        int opcion = Entrada.leerEnteroEnRango(teclado, "Elija una opción: ", 0, 2);

        if (opcion == 1) {
            actualizarProducto(inventario, teclado);
        } else if (opcion == 2) {
            actualizarCategoria(inventario, teclado);
        }
    }

    private static void actualizarProducto(Inventario inventario, Scanner teclado) {
        System.out.println("\n--- ACTUALIZAR PRODUCTO ---");
        int codigo = Entrada.leerCodigo(teclado, "Ingrese el código del producto a actualizar: ");
        Nodo producto = inventario.buscarProducto(codigo);
        if (producto == null) {
            System.out.println("Producto no encontrado para actualizar.");
            return;
        }

        int opcion;
        do {
            System.out.printf("%nProducto actual -> Código: %08d | Nombre: %s | Precio: S/ %.2f | Stock: %d%n",
                    producto.codigo, producto.nombre, producto.precio, producto.stock);
            System.out.printf("1. Código (solo los 6 dígitos finales, el inicio %02d queda fijo)%n", producto.getPrefijo());
            System.out.println("2. Nombre");
            System.out.println("3. Precio");
            System.out.println("4. Stock");
            System.out.println("0. Terminar");
            opcion = Entrada.leerEnteroEnRango(teclado, "¿Qué desea actualizar?: ", 0, 4);

            switch (opcion) {
                case 1:
                    cambiarCodigo(inventario, teclado, producto);
                    break;
                case 2:
                    producto.nombre = Entrada.leerTexto(teclado, "Ingrese el nuevo nombre: ");
                    System.out.println("Nombre actualizado.");
                    break;
                case 3:
                    producto.precio = Entrada.leerDecimalNoNegativo(teclado, "Ingrese el nuevo precio: ");
                    System.out.println("Precio actualizado.");
                    break;
                case 4:
                    producto.stock = Entrada.leerEnteroNoNegativo(teclado, "Ingrese el nuevo stock: ");
                    System.out.println("Stock actualizado.");
                    break;
                default:
                    break;
            }
        } while (opcion != 0);
        System.out.println("Producto actualizado correctamente.");
    }

    private static void cambiarCodigo(Inventario inventario, Scanner teclado, Nodo producto) {
        int prefijo = producto.getPrefijo();
        System.out.printf("Número inicial fijo: %02d%n", prefijo);
        int sufijo = Entrada.leerSufijo(teclado, "Ingrese los 6 dígitos nuevos: ");
        int nuevoCodigo = prefijo * 1000000 + sufijo;

        if (nuevoCodigo == producto.codigo) {
            System.out.println("El código no cambió.");
        } else if (inventario.buscarProducto(nuevoCodigo) != null) {
            System.out.println("[ERROR]: ID ya existente o duplicada. El código no fue modificado.");
        } else {
            inventario.cambiarCodigo(producto, nuevoCodigo);
            System.out.printf("Código actualizado a %08d.%n", producto.codigo);
        }
    }

    private static void actualizarCategoria(Inventario inventario, Scanner teclado) {
        System.out.println("\n--- ACTUALIZAR CATEGORÍA ---");
        if (inventario.categorias.estaVacia()) {
            System.out.println("No hay categorías registradas.");
            return;
        }
        inventario.categorias.mostrar();
        int prefijoActual = Entrada.leerEntero(teclado, "Ingrese el número inicial de la categoría a modificar: ");
        Categoria categoria = inventario.categorias.buscar(prefijoActual);
        if (categoria == null) {
            System.out.println("Categoría no encontrada.");
            return;
        }

        int nuevoPrefijo;
        while (true) {
            nuevoPrefijo = Entrada.leerEntero(teclado, "Nuevo número inicial (10 a 99, 0 para cancelar): ");
            if (nuevoPrefijo == 0) {
                System.out.println("Actualización cancelada.");
                return;
            }
            if (nuevoPrefijo < 10 || nuevoPrefijo > 99) {
                System.out.println("Error: el número inicial debe tener 2 dígitos (10 a 99).");
                continue;
            }
            if (nuevoPrefijo != categoria.prefijo && inventario.categorias.existe(nuevoPrefijo)) {
                System.out.println("[ERROR]: el número inicial " + nuevoPrefijo + " ya pertenece a otra categoría.");
                System.out.println("Números iniciales libres recomendados: " + inventario.categorias.sugerenciasTexto());
                continue;
            }
            break;
        }

        System.out.print("Nuevo nombre (Enter para dejarlo igual): ");
        String nuevoNombre = teclado.nextLine().trim();
        if (!nuevoNombre.isEmpty() && !nuevoNombre.equalsIgnoreCase(categoria.nombre)) {
            if (inventario.categorias.existeNombre(nuevoNombre)) {
                System.out.println("Ya existe una categoría con ese nombre; se conserva el nombre actual.");
            } else {
                categoria.nombre = nuevoNombre;
            }
        }

        if (nuevoPrefijo != categoria.prefijo) {
            int anterior = categoria.prefijo;
            int actualizados = inventario.cambiarPrefijoCategoria(categoria, nuevoPrefijo);
            System.out.println("Número inicial cambiado de " + anterior + " a " + nuevoPrefijo
                    + ". Productos con código actualizado: " + actualizados);
        } else {
            System.out.println("Categoría actualizada.");
        }
    }
}
