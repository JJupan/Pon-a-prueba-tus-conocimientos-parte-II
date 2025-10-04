package service;

public class Foto {
    private String pathToFile;
    private TipoArchivo tipoArchivo;
    private float tamaño;

    public Foto(String pathToFile, TipoArchivo tipoArchivo, float tamaño) {
        this.pathToFile = pathToFile;
        this.tipoArchivo = tipoArchivo;
        setTamañoMax(tamaño);
    }

    public boolean setTamañoMax(float tamaño) {
        if (tamaño <= 100.0) {
            this.tamaño = tamaño;
            return true;
        }
        return false;
    }

    public String getPathToFile() {
        return pathToFile;
    }

    public void setPathToFile(String pathToFile) {
        this.pathToFile = pathToFile;
    }

    public TipoArchivo getTipoArchivo() {
        return tipoArchivo;
    }

    public void setTipoArchivo(TipoArchivo tipoArchivo) {
        this.tipoArchivo = tipoArchivo;
    }

    public float getTamaño() {
        return tamaño;
    }

    public String toString() {
        return pathToFile + " (" + tipoArchivo + ") Tamaño: " + tamaño + "Kb";
    }
}
