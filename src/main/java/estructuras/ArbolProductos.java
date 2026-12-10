package estructuras;

import modelo.Nodo;
import modelo.NodoArbol;

// Árbol binario de búsqueda ordenado por código de producto
public class ArbolProductos {
    private NodoArbol raiz;

    public boolean insertar(Nodo producto) {
        if (buscar(producto.codigo) != null) {
            return false;
        }
        raiz = insertar(raiz, producto);
        return true;
    }

    private NodoArbol insertar(NodoArbol nodo, Nodo producto) {
        if (nodo == null) {
            return new NodoArbol(producto);
        }
        if (producto.codigo < nodo.producto.codigo) {
            nodo.izquierdo = insertar(nodo.izquierdo, producto);
        } else {
            nodo.derecho = insertar(nodo.derecho, producto);
        }
        return nodo;
    }

    public Nodo buscar(int codigo) {
        NodoArbol actual = raiz;
        while (actual != null) {
            if (codigo == actual.producto.codigo) {
                return actual.producto;
            }
            actual = (codigo < actual.producto.codigo) ? actual.izquierdo : actual.derecho;
        }
        return null;
    }

    public boolean eliminar(int codigo) {
        if (buscar(codigo) == null) {
            return false;
        }
        raiz = eliminar(raiz, codigo);
        return true;
    }

    private NodoArbol eliminar(NodoArbol nodo, int codigo) {
        if (nodo == null) {
            return null;
        }
        if (codigo < nodo.producto.codigo) {
            nodo.izquierdo = eliminar(nodo.izquierdo, codigo);
        } else if (codigo > nodo.producto.codigo) {
            nodo.derecho = eliminar(nodo.derecho, codigo);
        } else {
            if (nodo.izquierdo == null) {
                return nodo.derecho;
            }
            if (nodo.derecho == null) {
                return nodo.izquierdo;
            }
            NodoArbol sucesor = nodo.derecho;
            while (sucesor.izquierdo != null) {
                sucesor = sucesor.izquierdo;
            }
            nodo.producto = sucesor.producto;
            nodo.derecho = eliminar(nodo.derecho, sucesor.producto.codigo);
        }
        return nodo;
    }

    // Vuelve a armar el árbol a partir de la lista (se usa cuando cambian varios códigos a la vez)
    public void reconstruir(ListaProductos lista) {
        raiz = null;
        Nodo actual = lista.inicio;
        while (actual != null) {
            insertar(actual);
            actual = actual.siguiente;
        }
    }
}
