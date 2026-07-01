package modelo;

import java.io.Serializable;

public class Muestra implements Serializable {
    private static final long serialVersionUID = 1L;
    private String codigo;
    private String descripcion;
    private String matrizStr;
    private String estado; 
    private Investigador investigadorAsignado;
    private int[][] matrizM1;

    public Muestra(String codigo, String descripcion, String matrizStr) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.matrizStr = matrizStr;
        this.estado = "Ingreso"; 
        this.investigadorAsignado = null; 
        this.inicializarMatrizM1();
    }

    private void inicializarMatrizM1() {
        String[] elements = matrizStr.split(";");
        int n = (int) Math.sqrt(elements.length);
        this.matrizM1 = new int[n][n];
        int idx = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                this.matrizM1[i][j] = Integer.parseInt(elements[idx++].trim());
            }
        }
    }

    public String getCodigo() { return codigo; }
    public String getDescripcion() { return descripcion; }
    
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    
    public Investigador getInvestigadorAsignado() { return investigadorAsignado; }
    public void setInvestigadorAsignado(Investigador investigador) { this.investigadorAsignado = investigador; }
    
    public int[][] getMatrizM1() { return matrizM1; }
}