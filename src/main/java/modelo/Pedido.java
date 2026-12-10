package modelo;

// Nodo de la cola dinámica de pedidos
public class Pedido {
    public String cliente;
    public int codigoProducto;
    public int cantidad;
    public Pedido siguiente;

    public Pedido(String cliente, int codigoProducto, int cantidad) {
        this.cliente = cliente;
        this.codigoProducto = codigoProducto;
        this.cantidad = cantidad;
        this.siguiente = null;
    }
}
