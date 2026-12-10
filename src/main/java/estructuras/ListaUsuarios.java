package estructuras;

import modelo.Usuario;

// Lista enlazada de usuarios del sistema
public class ListaUsuarios {
    private Usuario cabeza;
    private int tamanio;

    public int contar() {
        return tamanio;
    }

    public void agregar(Usuario nuevo) {
        nuevo.siguiente = null;
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Usuario actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
        tamanio++;
    }

    // No distingue mayúsculas de minúsculas
    public Usuario buscar(String nombre) {
        Usuario actual = cabeza;
        while (actual != null) {
            if (actual.nombre.equalsIgnoreCase(nombre)) {
                return actual;
            }
            actual = actual.siguiente;
        }
        return null;
    }

    public boolean eliminar(String nombre) {
        Usuario anterior = null;
        Usuario actual = cabeza;
        while (actual != null) {
            if (actual.nombre.equalsIgnoreCase(nombre)) {
                if (anterior == null) {
                    cabeza = actual.siguiente;
                } else {
                    anterior.siguiente = actual.siguiente;
                }
                actual.siguiente = null;
                tamanio--;
                return true;
            }
            anterior = actual;
            actual = actual.siguiente;
        }
        return false;
    }

    public void mostrar() {
        System.out.println("\n---------- USUARIOS ----------");
        Usuario actual = cabeza;
        int n = 1;
        while (actual != null) {
            System.out.printf("%d. Usuario: %s | Contraseña: %s | Rol: %s%n", n++, actual.nombre, actual.clave, actual.rolesTexto());
            actual = actual.siguiente;
        }
    }
}
