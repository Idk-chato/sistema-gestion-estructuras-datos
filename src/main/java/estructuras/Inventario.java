package estructuras;

import modelo.Categoria;
import modelo.Nodo;

// Agrupa todas las estructuras del sistema para pasarlas juntas a las acciones
public class Inventario {
    public ListaProductos lista = new ListaProductos();      // para mostrar y ordenar
    public ArbolProductos arbol = new ArbolProductos();      // para insertar, buscar, actualizar y eliminar
    public ListaCategorias categorias = new ListaCategorias();
    public ColaPedidos cola = new ColaPedidos();

    public Inventario() {
        // Datos estáticos iniciales
        categorias.agregar(new Categoria(10, "Frutas"));
        categorias.agregar(new Categoria(20, "Teléfonos"));
        categorias.agregar(new Categoria(21, "Tablets"));
        categorias.agregar(new Categoria(22, "Laptops"));
        categorias.agregar(new Categoria(24, "Televisores"));

        agregarProducto(new Nodo(10121730, "Fresas", 6.50, 40));
        agregarProducto(new Nodo(20150320, "Samsung Galaxy A15", 750.00, 12));
        agregarProducto(new Nodo(21080145, "Lenovo Tab M10", 620.00, 8));
        agregarProducto(new Nodo(22030210, "Laptop HP 15\"", 2100.00, 5));
        agregarProducto(new Nodo(24251638, "TV Hisense 50\"", 1450.00, 6));
    }

    public void agregarProducto(Nodo producto) {
        lista.agregarAlFinal(producto);
        arbol.insertar(producto);
    }

    public Nodo buscarProducto(int codigo) {
        return arbol.buscar(codigo);
    }

    public boolean eliminarProducto(int codigo) {
        boolean eliminado = arbol.eliminar(codigo);
        lista.eliminar(codigo);
        return eliminado;
    }

    // Cambia el código de un producto manteniendo ordenado el árbol
    public void cambiarCodigo(Nodo producto, int nuevoCodigo) {
        arbol.eliminar(producto.codigo);
        producto.codigo = nuevoCodigo;
        arbol.insertar(producto);
    }

    // Cambia el número inicial de una categoría y actualiza los códigos de sus productos.
    // Devuelve cuántos productos se actualizaron.
    public int cambiarPrefijoCategoria(Categoria categoria, int nuevoPrefijo) {
        int anterior = categoria.prefijo;
        int actualizados = 0;
        Nodo actual = lista.inicio;
        while (actual != null) {
            if (actual.getPrefijo() == anterior) {
                actual.codigo = nuevoPrefijo * 1000000 + (actual.codigo % 1000000);
                actualizados++;
            }
            actual = actual.siguiente;
        }
        arbol.reconstruir(lista);

        categorias.eliminar(anterior);
        categoria.prefijo = nuevoPrefijo;
        categorias.agregar(categoria);
        return actualizados;
    }

    // Elimina la categoría y todos sus productos. Devuelve cuántos productos se eliminaron.
    public int eliminarCategoria(int prefijo) {
        int eliminados = lista.eliminarPorPrefijo(prefijo);
        arbol.reconstruir(lista);
        categorias.eliminar(prefijo);
        return eliminados;
    }

    // Muestra el inventario como cuadro de doble entrada: filas = productos, columnas = datos.
    // Las filas se agrupan por categoría (en el orden de la lista de categorías).
    public void mostrar(String titulo) {
        System.out.println("\n---------- " + titulo + " ----------");
        System.out.println("Total de productos: " + lista.contar());
        if (categorias.estaVacia()) {
            System.out.println("No hay categorías registradas.");
            return;
        }
        String[] encabezado = { "CODIGO", "CATEGORIA", "NOMBRE", "PRECIO", "STOCK" };
        int[] ancho = new int[5];
        for (int i = 0; i < 5; i++) {
            ancho[i] = encabezado[i].length();
        }
        ancho[0] = Math.max(ancho[0], 8);
        ancho[2] = Math.max(ancho[2], "(sin productos)".length());

        // Primer recorrido: calcula el ancho de cada columna
        Categoria c = categorias.inicio;
        while (c != null) {
            ancho[1] = Math.max(ancho[1], c.nombre.length());
            Nodo p = lista.inicio;
            while (p != null) {
                if (p.getPrefijo() == c.prefijo) {
                    ancho[2] = Math.max(ancho[2], p.nombre.length());
                    ancho[3] = Math.max(ancho[3], textoPrecio(p).length());
                    ancho[4] = Math.max(ancho[4], String.valueOf(p.stock).length());
                }
                p = p.siguiente;
            }
            c = c.siguiente;
        }

        // Segundo recorrido: imprime el cuadro
        String linea = lineaHorizontal(ancho);
        System.out.println(linea);
        System.out.println(fila(encabezado, ancho));
        System.out.println(linea);
        c = categorias.inicio;
        while (c != null) {
            boolean hayProductos = false;
            Nodo p = lista.inicio;
            while (p != null) {
                if (p.getPrefijo() == c.prefijo) {
                    hayProductos = true;
                    String[] celdas = { String.format("%08d", p.codigo), c.nombre, p.nombre, textoPrecio(p), String.valueOf(p.stock) };
                    System.out.println(fila(celdas, ancho));
                }
                p = p.siguiente;
            }
            if (!hayProductos) {
                String[] celdas = { String.format("%02d", c.prefijo), c.nombre, "(sin productos)", "-", "-" };
                System.out.println(fila(celdas, ancho));
            }
            System.out.println(linea);
            c = c.siguiente;
        }
    }

    private String textoPrecio(Nodo p) {
        return String.format("S/ %.2f", p.precio);
    }

    private String lineaHorizontal(int[] ancho) {
        StringBuilder sb = new StringBuilder("+");
        for (int a : ancho) {
            sb.append("-".repeat(a + 2)).append("+");
        }
        return sb.toString();
    }

    // Texto a la izquierda; PRECIO y STOCK (columnas 3 y 4) alineados a la derecha
    private String fila(String[] celdas, int[] ancho) {
        StringBuilder sb = new StringBuilder("|");
        for (int i = 0; i < celdas.length; i++) {
            String formato = (i >= 3) ? " %" + ancho[i] + "s |" : " %-" + ancho[i] + "s |";
            sb.append(String.format(formato, celdas[i]));
        }
        return sb.toString();
    }
}