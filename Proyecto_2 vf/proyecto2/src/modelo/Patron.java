package modelo;

import java.io.Serializable;

public class Patron implements Serializable {
    private static final long serialVersionUID = 1L;
    private String codigo;
    private String nombre;
    private String patronStr;
    private int[][] matriz;

    public Patron(String codigo, String nombre, String patronStr) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.patronStr = patronStr;
        this.inicializarMatriz();
    }

    private void inicializarMatriz() {
        String[] elements = patronStr.split(";");
        int n = (int) Math.sqrt(elements.length);
        this.matriz = new int[n][n];
        int idx = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                this.matriz[i][j] = Integer.parseInt(elements[idx++].trim());
            }
        }
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getPatronStr() { return patronStr; }
    public int[][] getMatriz() { return matriz; }
}
