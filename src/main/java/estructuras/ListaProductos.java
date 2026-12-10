package estructuras;

import modelo.Nodo;

public class ListaProductos {
    public Nodo inicio;

    public void agregarAlFinal(Nodo nuevo) {
        nuevo.siguiente = null;
        if (inicio == null) {
            inicio = nuevo;
            return;
        }
        Nodo actual = inicio;
        while (actual.siguiente != null) {
            actual = actual.siguiente;
        }
        actual.siguiente = nuevo;
    }

    public boolean eliminar(int codigo) {
        if (inicio == null) {
            return false;
        }
        if (inicio.codigo == codigo) {
            inicio = inicio.siguiente;
            return true;
        }
        Nodo anterior = inicio;
        while (anterior.siguiente != null && anterior.siguiente.codigo != codigo) {
            anterior = anterior.siguiente;
        }
        if (anterior.siguiente == null) {
            return false;
        }
        anterior.siguiente = anterior.siguiente.siguiente;
        return true;
    }

    // Elimina todos los productos de una categoría y devuelve cuántos eliminó
    public int eliminarPorPrefijo(int prefijo) {
        int eliminados = 0;
        while (inicio != null && inicio.getPrefijo() == prefijo) {
            inicio = inicio.siguiente;
            eliminados++;
        }
        if (inicio == null) {
            return eliminados;
        }
        Nodo actual = inicio;
        while (actual.siguiente != null) {
            if (actual.siguiente.getPrefijo() == prefijo) {
                actual.siguiente = actual.siguiente.siguiente;
                eliminados++;
            } else {
                actual = actual.siguiente;
            }
        }
        return eliminados;
    }

    public int contar() {
        int total = 0;
        Nodo actual = inicio;
        while (actual != null) {
            total++;
            actual = actual.siguiente;
        }
        return total;
    }

    public int contarPorPrefijo(int prefijo) {
        int total = 0;
        Nodo actual = inicio;
        while (actual != null) {
            if (actual.getPrefijo() == prefijo) {
                total++;
            }
            actual = actual.siguiente;
        }
        return total;
    }

    // Ordena por categoría (prefijo ascendente) y, dentro de cada una, por código.
    // Reenlaza los nodos (no copia datos) para no romper las referencias del árbol.
    public void ordenar(boolean ascendente) {
        Nodo ordenada = null;
        Nodo actual = inicio;
        while (actual != null) {
            Nodo siguiente = actual.siguiente;
            actual.siguiente = null;
            if (ordenada == null || antes(actual, ordenada, ascendente)) {
                actual.siguiente = ordenada;
                ordenada = actual;
            } else {
                Nodo aux = ordenada;
                while (aux.siguiente != null && !antes(actual, aux.siguiente, ascendente)) {
                    aux = aux.siguiente;
                }
                actual.siguiente = aux.siguiente;
                aux.siguiente = actual;
            }
            actual = siguiente;
        }
        inicio = ordenada;
    }

    private boolean antes(Nodo a, Nodo b, boolean ascendente) {
        if (a.getPrefijo() != b.getPrefijo()) {
            return a.getPrefijo() < b.getPrefijo();
        }
        return ascendente ? a.codigo < b.codigo : a.codigo > b.codigo;
    }
}
