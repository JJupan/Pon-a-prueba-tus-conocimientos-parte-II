package service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Persona {
    private String nombre;
    private String apellidos;
    private List<Lugar> lugaresFrecuentes;
    private Foto foto;
    private List<Perfil> perfiles;

    public Persona(String nombre, String apellidos) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.lugaresFrecuentes = new ArrayList<>();
        this.perfiles = new ArrayList<>();
    }

    public void agregarLugarFrecuente(Lugar lugar) {
        lugaresFrecuentes.add(lugar);
    }

    public void agregarPerfil(Perfil perfil) {
        perfiles.add(perfil);
    }

    public void setFoto(Foto foto) {
        this.foto = foto;
    }

    public void setLugaresFrecuentes(Lugar[] lugaresFrecuentes) {
        if (lugaresFrecuentes == null) {
            this.lugaresFrecuentes = new ArrayList<>();
        } else {
            this.lugaresFrecuentes = new ArrayList<>(Arrays.asList(lugaresFrecuentes));
        }
    }

    public List<Lugar> getLugaresFrecuentes() {
        return lugaresFrecuentes;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public Foto getFoto() {
        return foto;
    }

    public List<Perfil> getPerfiles() {
        return perfiles;
    }

    public String toString() {
        return nombre + " " + apellidos + " | Lugares: " + lugaresFrecuentes.size()
                + " | Perfiles: " + perfiles.size();
    }
}
