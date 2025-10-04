package service;

public class Lugar {
    private String nombre;
    private String direccion;
    private Telefono telefono;

    public Lugar(String nombre, String direccion, Telefono telefono) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Telefono getTelefono() {
        return telefono;
    }

    public void setTelefono(Telefono telefono) {
        this.telefono = telefono;
    }

    public String toString() {
        return nombre + " - " + direccion + " Tel: " + telefono;
    }
}
