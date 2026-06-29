package PROYECTO2.modelo;

import java.io.Serializable;

public class Muestra implements Serializable {

    private String codigo;
    private String descripcion;
    private int[][] patron;
    private String estado;

    public Muestra(String codigo, String descripcion, int[][] patron) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.patron = patron;
        this.estado = "Ingreso";
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int[][] getPatron() {
        return patron;
    }

    public String getEstado() {
        return estado;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setPatron(int[][] patron) {
        this.patron = patron;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}