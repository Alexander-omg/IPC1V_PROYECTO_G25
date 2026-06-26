package Modelo;

import java.io.Serializable;

public class Muestra implements Serializable {

    private String codigo;
    private String descripcion;
    private int[][] patron;
    private String estado;

    public Muestra(String codigo, String descripcion,
                   int[][] patron) {

        this.codigo = codigo;
        this.descripcion = descripcion;
        this.patron = patron;
        this.estado = "Ingreso";
    }

}