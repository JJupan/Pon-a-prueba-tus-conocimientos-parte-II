package service;

public class TipoArchivo {
    private String tipo;

    public TipoArchivo(String tipo) {
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String toString() {
        return tipo;
    }
}

