package modelo;

public class Categoria {
    public int prefijo;      // número inicial (10 a 99)
    public String nombre;
    public Categoria siguiente;

    public Categoria(int prefijo, String nombre) {
        this.prefijo = prefijo;
        this.nombre = nombre;
        this.siguiente = null;
    }
}
