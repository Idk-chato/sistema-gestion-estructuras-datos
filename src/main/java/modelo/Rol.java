package modelo;

// Categorías del sistema. ADMIN entra a todas; los demás solo a las que tengan asignadas.
public enum Rol {
    MANTENIMIENTO("Mantenimiento"),
    ATENCION("Atención al cliente"),
    REPORTES("Reportes"),
    ADMIN("Admin");

    public final String etiqueta;

    Rol(String etiqueta) {
        this.etiqueta = etiqueta;
    }
}
