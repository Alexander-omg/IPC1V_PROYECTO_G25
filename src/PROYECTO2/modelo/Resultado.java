package PROYECTO2.modelo;

import java.io.Serializable;

public class Resultado implements Serializable {

    private int numeroAnalisis;
    private String codigoMuestra;
    private String codigoPatron;
    private String fecha;
    private String hora;
    private String resultado;

    public Resultado(int numeroAnalisis,
                     String codigoMuestra,
                     String codigoPatron,
                     String fecha,
                     String hora,
                     String resultado) {

        this.numeroAnalisis = numeroAnalisis;
        this.codigoMuestra = codigoMuestra;
        this.codigoPatron = codigoPatron;
        this.fecha = fecha;
        this.hora = hora;
        this.resultado = resultado;
    }

    public int getNumeroAnalisis() {
        return numeroAnalisis;
    }

    public String getCodigoMuestra() {
        return codigoMuestra;
    }

    public String getCodigoPatron() {
        return codigoPatron;
    }

    public String getFecha() {
        return fecha;
    }

    public String getHora() {
        return hora;
    }

    public String getResultado() {
        return resultado;
    }
}