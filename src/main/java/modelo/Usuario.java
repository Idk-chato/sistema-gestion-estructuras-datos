package modelo;

// Nodo de la lista de usuarios. Un usuario puede tener varios roles (excepto Admin, que es único).
public class Usuario {
    public String nombre;
    public String clave;
    public Usuario siguiente;
    private final boolean[] roles = new boolean[Rol.values().length];

    public Usuario(String nombre, String clave) {
        this.nombre = nombre;
        this.clave = clave;
        this.siguiente = null;
    }

    public boolean tiene(Rol rol) {
        return roles[rol.ordinal()];
    }

    public void setRol(Rol rol, boolean valor) {
        roles[rol.ordinal()] = valor;
    }

    public boolean esAdmin() {
        return tiene(Rol.ADMIN);
    }

    // El admin puede entrar a cualquier categoría
    public boolean puedeEntrar(Rol rol) {
        return esAdmin() || tiene(rol);
    }

    public String rolesTexto() {
        if (esAdmin()) {
            return "admin";
        }
        StringBuilder sb = new StringBuilder();
        for (Rol r : Rol.values()) {
            if (tiene(r)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(r.etiqueta.toLowerCase());
            }
        }
        return sb.length() > 0 ? sb.toString() : "(sin roles)";
    }
}
