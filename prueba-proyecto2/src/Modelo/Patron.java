package Modelo;

import java.io.Serializable;

public class Patron implements Serializable {

    private String codigo;
    private String nombre;
    private int[][] matriz;

    public Patron(String codigo, String nombre,
                  int[][] matriz) {

        this.codigo = codigo;
        this.nombre = nombre;
        this.matriz = matriz;
    }

}