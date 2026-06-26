package PROYECTO2.modelo;

import java.io.Serializable;

public class Investigador implements Serializable {

    private String codigo;
    private String nombre;
    private String genero;
    private String contrasena;
    private int experimentos;

    public Investigador(String codigo, String nombre, String genero, String contrasena) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.genero = genero;
        this.contrasena = contrasena;
        this.experimentos = 0;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getGenero() {
        return genero;
    }

    public String getContrasena() {
        return contrasena;
    }

    public int getExperimentos() {
        return experimentos;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public void setExperimentos(int experimentos) {
        this.experimentos = experimentos;
    }
}