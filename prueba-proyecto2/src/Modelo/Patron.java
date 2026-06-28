package Modelo;

import java.io.Serializable;

public class Patron implements Serializable {

    private String codigo;
    private String nombre;
    private int[][] matriz;

    public Patron(String codigo, String nombre, int[][] matriz) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.matriz = matriz;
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

    public int[][] getMatriz() {
        return matriz;
    }

    public void setMatriz(int[][] matriz) {
        this.matriz = matriz;
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre;
    }
}