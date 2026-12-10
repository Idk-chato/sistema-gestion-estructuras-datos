package estructuras;

import modelo.Pedido;

// Cola dinámica (FIFO): el primer pedido que entra es el primero en atenderse
public class ColaPedidos {
    private Pedido frente;
    private Pedido fin;
    private int tamanio;

    public boolean estaVacia() {
        return frente == null;
    }

    public int getTamanio() {
        return tamanio;
    }

    public void encolar(Pedido nuevo) {
        nuevo.siguiente = null;
        if (fin == null) {
            frente = nuevo;
        } else {
            fin.siguiente = nuevo;
        }
        fin = nuevo;
        tamanio++;
    }

    public Pedido desencolar() {
        if (frente == null) {
            return null;
        }
        Pedido atendido = frente;
        frente = frente.siguiente;
        if (frente == null) {
            fin = null;
        }
        atendido.siguiente = null;
        tamanio--;
        return atendido;
    }

    public Pedido getFrente() {
        return frente;
    }
}
