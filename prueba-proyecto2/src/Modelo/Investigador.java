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

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getGenero() {
        return genero;
    }

    public String getPassword() {
        return password;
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

    public void setPassword(String password) {
        this.password = password;
    }
}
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
