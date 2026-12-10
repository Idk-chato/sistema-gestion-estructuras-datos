package modelo;

// Nodo del árbol binario: guarda una referencia al mismo producto (Nodo) de la lista enlazada
public class NodoArbol {
    public Nodo producto;
    public NodoArbol izquierdo;
    public NodoArbol derecho;

    public NodoArbol(Nodo producto) {
        this.producto = producto;
        this.izquierdo = null;
        this.derecho = null;
    }
}
