package Modelo;

import java.io.Serializable;

public class Muestra implements Serializable {

    private String codigo;
    private String descripcion;
    private int[][] patron;
    private String estado;
    private String investigadorAsignado;

    public Muestra(String codigo, String descripcion, int[][] patron) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.patron = patron;
        this.estado = "Ingreso";
        this.investigadorAsignado = null;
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

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getInvestigadorAsignado() {
        return investigadorAsignado;
    }

    public void setInvestigadorAsignado(String investigadorAsignado) {
        this.investigadorAsignado = investigadorAsignado;
    }

    @Override
    public String toString() {
        return codigo + " - " + descripcion;
    }
}