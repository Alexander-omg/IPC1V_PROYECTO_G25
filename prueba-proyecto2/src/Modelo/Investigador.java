package Modelo;

import java.io.Serializable;

public class Investigador implements Serializable {

    private String codigo;
    private String nombre;
    private String genero;
    private String password;
    private int experimentos;

    public Investigador(String codigo, String nombre,
                        String genero, String password) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.genero = genero;
        this.password = password;
        this.experimentos = 0;
    }
    
}