package Main;

import java.util.Scanner;
import acciones.*;
import estructuras.Inventario;
import estructuras.ListaUsuarios;
import modelo.Rol;
import modelo.Usuario;

public class TiendaNo {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Inventario inventario = new Inventario();

        // El administrador ya existe en el sistema, pero al iniciar nadie tiene sesión abierta
        ListaUsuarios usuarios = new ListaUsuarios();
        Usuario admin = new Usuario("stefano", "u24251638");
        admin.setRol(Rol.ADMIN, true);
        usuarios.agregar(admin);

        Usuario actual = null;
        boolean salir = false;

        while (!salir) {
            mostrarMenu(actual);
            int opcion = Entrada.leerEntero(teclado, "Elija una opción: ");

            switch (opcion) {
                case 1:
                    actual = autenticar(actual, usuarios, teclado, "Mantenimiento");
                    if (tieneAcceso(actual, Rol.MANTENIMIENTO)) {
                        Menus.mantenimiento(inventario, teclado);
                    }
                    break;
                case 2:
                    actual = autenticar(actual, usuarios, teclado, "Atención al cliente");
                    if (tieneAcceso(actual, Rol.ATENCION)) {
                        Menus.atencionCliente(inventario, teclado);
                    }
                    break;
                case 3:
                    actual = autenticar(actual, usuarios, teclado, "Reportes");
                    if (tieneAcceso(actual, Rol.REPORTES)) {
                        Menus.reportes(inventario, teclado);
                    }
                    break;
                case 4:
                    actual = autenticar(actual, usuarios, teclado, "Administración");
                    if (tieneAcceso(actual, Rol.ADMIN)) {
                        Administrar.ejecutar(usuarios, teclado);
                    }
                    break;
                case 5:
                    if (actual != null) {
                        System.out.println("Sesión cerrada. Hasta pronto, " + actual.nombre + ".");
                        actual = null;
                    } else {
                        System.out.println("Opción no válida.");
                    }
                    break;
                case 6:
                    if (actual != null) {
                        Login.cambiarMiClave(actual, teclado);
                    } else {
                        System.out.println("Opción no válida.");
                    }
                    break;
                case 0:
                    salir = true;
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }

        System.out.println("\nPrograma finalizado. ¡Gracias!");
        teclado.close();
    }

    // Si ya hay sesión abierta se conserva; si no, pide usuario y contraseña (null si cancela)
    private static Usuario autenticar(Usuario actual, ListaUsuarios usuarios, Scanner teclado, String destino) {
        if (actual != null) {
            return actual;
        }
        return Login.iniciar(usuarios, teclado, destino);
    }

    // Sin sesión: solo las categorías. Con sesión: usuario, rol y solo lo que su rol permite.
    private static void mostrarMenu(Usuario usuario) {
        System.out.println("\n##################################################");
        System.out.println("¡Sistema de inventario de la tienda!");
        if (usuario == null) {
            System.out.println("1. Mantenimiento.");
            System.out.println("2. Atención al cliente.");
            System.out.println("3. Reportes.");
            System.out.println("4. Administración.");
        } else {
            System.out.println("Usuario: " + usuario.nombre);
            System.out.println("Rol: " + usuario.rolesTexto());
            System.out.println("--------------------------------------------------");
            if (usuario.puedeEntrar(Rol.MANTENIMIENTO)) {
                System.out.println("1. Mantenimiento.");
            }
            if (usuario.puedeEntrar(Rol.ATENCION)) {
                System.out.println("2. Atención al cliente.");
            }
            if (usuario.puedeEntrar(Rol.REPORTES)) {
                System.out.println("3. Reportes.");
            }
            if (usuario.esAdmin()) {
                System.out.println("4. Administración.");
            }
            System.out.println("5. Cerrar sesión.");
            System.out.println("6. Cambiar mi contraseña.");
        }
        System.out.println("0. Salir.");
        System.out.println("##################################################");
    }

    private static boolean tieneAcceso(Usuario usuario, Rol rol) {
        if (usuario == null) {
            return false;
        }
        if (usuario.puedeEntrar(rol)) {
            return true;
        }
        System.out.println("Acceso denegado: su rol no incluye esta categoría.");
        return false;
    }
}
