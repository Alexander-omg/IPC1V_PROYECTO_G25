package modelo;

import java.io.Serializable;

public class Investigador implements Serializable {
    
    private static final long serialVersionUID = 1L;

    private String codigo;
    private String nombre;
    private String genero;
    private int experimentos;
    private String contrasenia;

    public Investigador(String codigo, String nombre, String genero, int experimentos, String contrasenia) {
        this.codigo = codigo.trim();
        this.nombre = nombre.trim();
        this.genero = genero.trim();
        this.experimentos = experimentos;
        this.contrasenia = contrasenia;
    }

    public Investigador(String codigo, String nombre, String genero, String contrasenia) {
        this.codigo = codigo.trim();
        this.nombre = nombre.trim();
        this.genero = genero.trim();
        this.experimentos = 0; 
        this.contrasenia = contrasenia;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getExperimentos() {
        return experimentos;
    }

    public void setExperimentos(int experimentos) {
        this.experimentos = experimentos;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    public void registrarNuevoExperimento() {
        this.experimentos++;
    }

    @Override
    public String toString() {
        return "Investigador [" + "Código: " + codigo + ", Nombre: " + nombre + 
               ", Género: " + genero + ", Experimentos: " + experimentos + "]";
    }
}