package estructuras;

import java.util.Arrays;
import modelo.Categoria;

public class ListaCategorias {
    public Categoria inicio;

    public boolean estaVacia() {
        return inicio == null;
    }

    public Categoria buscar(int prefijo) {
        Categoria actual = inicio;
        while (actual != null) {
            if (actual.prefijo == prefijo) {
                return actual;
            }
            actual = actual.siguiente;
        }
        return null;
    }

    public boolean existe(int prefijo) {
        return buscar(prefijo) != null;
    }

    public boolean existeNombre(String nombre) {
        Categoria actual = inicio;
        while (actual != null) {
            if (actual.nombre.equalsIgnoreCase(nombre)) {
                return true;
            }
            actual = actual.siguiente;
        }
        return false;
    }

    // Inserta manteniendo las categorías ordenadas por prefijo
    public void agregar(Categoria nueva) {
        nueva.siguiente = null;
        if (inicio == null || nueva.prefijo < inicio.prefijo) {
            nueva.siguiente = inicio;
            inicio = nueva;
            return;
        }
        Categoria actual = inicio;
        while (actual.siguiente != null && actual.siguiente.prefijo < nueva.prefijo) {
            actual = actual.siguiente;
        }
        nueva.siguiente = actual.siguiente;
        actual.siguiente = nueva;
    }

    public boolean eliminar(int prefijo) {
        if (inicio == null) {
            return false;
        }
        if (inicio.prefijo == prefijo) {
            inicio = inicio.siguiente;
            return true;
        }
        Categoria anterior = inicio;
        while (anterior.siguiente != null && anterior.siguiente.prefijo != prefijo) {
            anterior = anterior.siguiente;
        }
        if (anterior.siguiente == null) {
            return false;
        }
        anterior.siguiente = anterior.siguiente.siguiente;
        return true;
    }

    // Devuelve hasta 'cantidad' prefijos libres (los más bajos disponibles entre 10 y 99)
    public int[] sugerirLibres(int cantidad) {
        int[] libres = new int[cantidad];
        int n = 0;
        for (int p = 10; p <= 99 && n < cantidad; p++) {
            if (!existe(p)) {
                libres[n++] = p;
            }
        }
        return Arrays.copyOf(libres, n);
    }

    // Texto con los 5 números iniciales libres más bajos, ej: "14, 15, 16, 18, 19"
    public String sugerenciasTexto() {
        int[] libres = sugerirLibres(5);
        if (libres.length == 0) {
            return "(no quedan números iniciales libres)";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < libres.length; i++) {
            sb.append(libres[i]);
            if (i < libres.length - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }

    public String resumen() {
        StringBuilder sb = new StringBuilder();
        Categoria actual = inicio;
        while (actual != null) {
            sb.append(actual.prefijo).append(" = ").append(actual.nombre);
            if (actual.siguiente != null) {
                sb.append(", ");
            }
            actual = actual.siguiente;
        }
        return sb.toString();
    }

    public void mostrar() {
        System.out.println("Números iniciales definidos:");
        Categoria actual = inicio;
        if (actual == null) {
            System.out.println("  (no hay categorías registradas)");
        }
        while (actual != null) {
            System.out.printf("  %d -> %s%n", actual.prefijo, actual.nombre);
            actual = actual.siguiente;
        }
    }
}
