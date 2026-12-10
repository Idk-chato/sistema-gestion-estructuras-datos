package modelo;

public class Nodo {
    public int codigo;
    public String nombre;
    public double precio;
    public int stock;
    public Nodo siguiente;

    public Nodo(int codigo, String nombre, double precio, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.siguiente = null;
    }

    // Los 2 primeros dígitos del código de 8 dígitos indican la categoría
    public int getPrefijo() {
        return codigo / 1000000;
    }
}
