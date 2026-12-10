package acciones;

import java.util.Scanner;
import estructuras.ListaUsuarios;
import modelo.Rol;
import modelo.Usuario;

// Menú exclusivo del administrador: gestionar usuarios, roles y contraseñas
public class Administrar {

    public static void ejecutar(ListaUsuarios usuarios, Scanner teclado) {
        int op;
        do {
            System.out.println("\n---------- ADMINISTRACIÓN ----------");
            System.out.println("1. Ver usuarios.");
            System.out.println("2. Agregar usuario.");
            System.out.println("3. Modificar roles.");
            System.out.println("4. Cambiar contraseña.");
            System.out.println("5. Eliminar usuario.");
            System.out.println("0. Volver.");
            op = Entrada.leerEnteroEnRango(teclado, "Elija qué acción realizará: ", 0, 5);
            switch (op) {
                case 1 -> {
                    usuarios.mostrar();
                    Entrada.pausa(teclado);
                }
                case 2 -> agregar(usuarios, teclado);
                case 3 -> modificarRoles(usuarios, teclado);
                case 4 -> cambiarClave(usuarios, teclado);
                case 5 -> eliminar(usuarios, teclado);
                default -> { }
            }
        } while (op != 0);
    }

    private static void agregar(ListaUsuarios usuarios, Scanner teclado) {
        System.out.println("\n--- AGREGAR USUARIO ---");
        String nombre;
        while (true) {
            nombre = Entrada.leerTexto(teclado, "Nombre del usuario (0 para cancelar): ");
            if (nombre.equals("0")) {
                System.out.println("Operación cancelada.");
                return;
            }
            if (usuarios.buscar(nombre) == null) {
                break;
            }
            System.out.println("[ERROR]: ya existe un usuario con ese nombre.");
        }
        String clave = Entrada.leerTexto(teclado, "Contraseña: ");
        Usuario nuevo = new Usuario(nombre, clave);
        pedirRoles(nuevo, teclado);
        usuarios.agregar(nuevo);
        System.out.println("Usuario '" + nombre + "' agregado con rol: " + nuevo.rolesTexto() + ".");
    }

    private static void modificarRoles(ListaUsuarios usuarios, Scanner teclado) {
        System.out.println("\n--- MODIFICAR ROLES ---");
        Usuario usuario = elegirUsuario(usuarios, teclado);
        if (usuario == null) {
            return;
        }
        if (usuario.esAdmin()) {
            System.out.println("Los roles del administrador no se pueden modificar.");
            return;
        }
        System.out.println("Roles actuales de " + usuario.nombre + ": " + usuario.rolesTexto());
        pedirRoles(usuario, teclado);
        System.out.println("Roles actualizados. Ahora: " + usuario.rolesTexto() + ".");
    }

    private static void cambiarClave(ListaUsuarios usuarios, Scanner teclado) {
        System.out.println("\n--- CAMBIAR CONTRASEÑA ---");
        Usuario usuario = elegirUsuario(usuarios, teclado);
        if (usuario == null) {
            return;
        }
        usuario.clave = Entrada.leerTexto(teclado, "Nueva contraseña para " + usuario.nombre + ": ");
        System.out.println("Contraseña actualizada.");
    }

    private static void eliminar(ListaUsuarios usuarios, Scanner teclado) {
        System.out.println("\n--- ELIMINAR USUARIO ---");
        Usuario usuario = elegirUsuario(usuarios, teclado);
        if (usuario == null) {
            return;
        }
        if (usuario.esAdmin()) {
            System.out.println("El administrador no se puede eliminar.");
            return;
        }
        if (Entrada.confirmar(teclado, "¿Eliminar a " + usuario.nombre + "? (S/N): ")) {
            usuarios.eliminar(usuario.nombre);
            System.out.println("Usuario eliminado.");
        } else {
            System.out.println("Operación cancelada.");
        }
    }

    // Muestra la lista y pide un nombre existente (0 para cancelar)
    private static Usuario elegirUsuario(ListaUsuarios usuarios, Scanner teclado) {
        usuarios.mostrar();
        while (true) {
            String nombre = Entrada.leerTexto(teclado, "Nombre del usuario (0 para cancelar): ");
            if (nombre.equals("0")) {
                System.out.println("Operación cancelada.");
                return null;
            }
            Usuario usuario = usuarios.buscar(nombre);
            if (usuario != null) {
                return usuario;
            }
            System.out.println("[ERROR]: ese usuario no existe.");
        }
    }

    // Se puede combinar cualquier rol menos Admin; mínimo uno
    private static void pedirRoles(Usuario usuario, Scanner teclado) {
        Rol[] asignables = { Rol.MANTENIMIENTO, Rol.ATENCION, Rol.REPORTES };
        while (true) {
            System.out.println("Asigne los roles (el rol Admin no se puede asignar):");
            boolean alguno = false;
            for (Rol rol : asignables) {
                boolean si = Entrada.confirmar(teclado, "¿" + rol.etiqueta + "? (S/N): ");
                usuario.setRol(rol, si);
                alguno |= si;
            }
            if (alguno) {
                return;
            }
            System.out.println("Error: el usuario debe tener al menos un rol.");
        }
    }
}
