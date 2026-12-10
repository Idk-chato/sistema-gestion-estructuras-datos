package acciones;

import java.util.Scanner;
import estructuras.Inventario;
import modelo.Nodo;
import modelo.Pedido;

// Cola dinámica de pedidos (FIFO)
public class Pedidos {
    public static void ejecutar(Inventario inventario, Scanner teclado) {
        System.out.println("\n---------- COLA DE PEDIDOS ----------");
        System.out.println("1. Encolar pedido");
        System.out.println("2. Atender pedido");
        System.out.println("3. Ver cola");
        System.out.println("0. Volver");
        int opcion = Entrada.leerEnteroEnRango(teclado, "Elija una opción: ", 0, 3);

        switch (opcion) {
            case 1:
                encolar(inventario, teclado);
                break;
            case 2:
                atender(inventario);
                break;
            case 3:
                verCola(inventario, teclado);
                break;
            default:
                break;
        }
    }

    private static void encolar(Inventario inventario, Scanner teclado) {
        System.out.println("\n--- ENCOLAR PEDIDO ---");
        String cliente = Entrada.leerTexto(teclado, "Nombre del cliente: ");
        int codigo = Entrada.leerCodigo(teclado, "Código del producto: ");

        Nodo producto = inventario.buscarProducto(codigo);
        if (producto == null) {
            System.out.println("Producto no encontrado. El pedido no fue registrado.");
            return;
        }
        System.out.println("Producto: " + producto.nombre + " (stock disponible: " + producto.stock + ")");
        int cantidad = Entrada.leerEnteroEnRango(teclado, "Cantidad: ", 1, 1000000);

        inventario.cola.encolar(new Pedido(cliente, codigo, cantidad));
        System.out.println("Pedido encolado. Posición en la cola: " + inventario.cola.getTamanio());
    }

    private static void atender(Inventario inventario) {
        System.out.println("\n--- ATENDER PEDIDO ---");
        Pedido pedido = inventario.cola.desencolar();
        if (pedido == null) {
            System.out.println("No hay pedidos en la cola.");
            return;
        }

        System.out.printf("Atendiendo a %s: %d x código %08d%n", pedido.cliente, pedido.cantidad, pedido.codigoProducto);
        Nodo producto = inventario.buscarProducto(pedido.codigoProducto);
        if (producto == null) {
            System.out.println("El producto ya no existe. Pedido descartado.");
        } else if (pedido.cantidad > producto.stock) {
            System.out.println("Stock insuficiente (disponible: " + producto.stock + "). Pedido rechazado.");
        } else {
            producto.stock -= pedido.cantidad;
            System.out.printf("Pedido atendido: %s | Total: S/ %.2f | Stock restante: %d%n",
                    producto.nombre, producto.precio * pedido.cantidad, producto.stock);
        }
        System.out.println("Pedidos pendientes: " + inventario.cola.getTamanio());
    }

    private static void verCola(Inventario inventario, Scanner teclado) {
        System.out.println("\n--- PEDIDOS PENDIENTES ---");
        if (inventario.cola.estaVacia()) {
            System.out.println("No hay pedidos en la cola.");
        } else {
            System.out.println("Total de pedidos: " + inventario.cola.getTamanio() + " (el primero de la lista se atiende primero)");
            Pedido actual = inventario.cola.getFrente();
            int posicion = 1;
            while (actual != null) {
                Nodo producto = inventario.buscarProducto(actual.codigoProducto);
                String nombre = (producto != null) ? producto.nombre : "(producto eliminado)";
                System.out.printf("%d. Cliente: %s | Código: %08d | Producto: %s | Cantidad: %d%n",
                        posicion, actual.cliente, actual.codigoProducto, nombre, actual.cantidad);
                actual = actual.siguiente;
                posicion++;
            }
        }
        Entrada.pausa(teclado);
    }
}
