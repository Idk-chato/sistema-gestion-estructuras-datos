package acciones;

import java.util.Scanner;
import estructuras.ListaUsuarios;
import modelo.Usuario;

public class Login {

    // Pide usuario y contraseña al elegir una categoría. Devuelve null si cancela (0).
    public static Usuario iniciar(ListaUsuarios usuarios, Scanner teclado, String destino) {
        System.out.println("\n========== INICIO DE SESIÓN ==========");
        System.out.println("Para entrar a " + destino + " ingrese sus credenciales.");
        while (true) {
            String nombre = Entrada.leerTexto(teclado, "Usuario (0 para cancelar): ");
            if (nombre.equals("0")) {
                System.out.println("Operación cancelada.");
                return null;
            }
            String clave = Entrada.leerTexto(teclado, "Contraseña: ");
            Usuario usuario = usuarios.buscar(nombre);
            if (usuario != null && usuario.clave.equals(clave)) {
                return usuario;
            }
            System.out.println("Error: usuario o contraseña incorrectos.");
        }
    }

    // Cada usuario puede cambiar su propia contraseña (pide la actual por seguridad)
    public static void cambiarMiClave(Usuario usuario, Scanner teclado) {
        System.out.println("\n---------- CAMBIAR MI CONTRASEÑA ----------");
        String actual = Entrada.leerTexto(teclado, "Contraseña actual (0 para cancelar): ");
        if (actual.equals("0")) {
            System.out.println("Operación cancelada.");
            return;
        }
        if (!usuario.clave.equals(actual)) {
            System.out.println("Error: la contraseña actual no es correcta.");
            return;
        }
        usuario.clave = Entrada.leerTexto(teclado, "Nueva contraseña: ");
        System.out.println("Contraseña actualizada.");
    }
}
