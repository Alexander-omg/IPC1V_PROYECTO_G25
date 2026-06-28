package Utilidades;

/**
 * Implementa el algoritmo matemático de análisis de experimentos descrito
 * en el enunciado del proyecto:
 *
 *   M1   = matriz de la muestra (N x N)
 *   MT1  = M1 * 3            (multiplicación escalar)
 *   MT2  = M1 * 7            (multiplicación escalar)
 *   MT3  = MT1 * MT2         (multiplicación de matrices)
 *   M2   = MT3 mod 2         (módulo 2, celda por celda)
 *
 * M2 es el resultado final, que debe compararse contra la matriz patrón
 * para determinar si el análisis fue exitoso o fallido.
 */
public class AlgoritmoMatrices {

    /**
     * Multiplica cada celda de la matriz por un escalar.
     */
    public static int[][] multiplicarEscalar(int[][] matriz, int escalar) {
        int n = matriz.length;
        int[][] resultado = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                resultado[i][j] = matriz[i][j] * escalar;
            }
        }
        return resultado;
    }

    /**
     * Multiplicación de matrices (producto matricial real), ambas N x N.
     */
    public static int[][] multiplicarMatrices(int[][] a, int[][] b) {
        int n = a.length;
        int[][] resultado = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int suma = 0;
                for (int k = 0; k < n; k++) {
                    suma += a[i][k] * b[k][j];
                }
                resultado[i][j] = suma;
            }
        }
        return resultado;
    }

    /**
     * Aplica módulo 2 a cada celda de la matriz.
     */
    public static int[][] modulo2(int[][] matriz) {
        int n = matriz.length;
        int[][] resultado = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                resultado[i][j] = matriz[i][j] % 2;
            }
        }
        return resultado;
    }

    /**
     * Ejecuta el algoritmo completo sobre la matriz de la muestra (M1)
     * y devuelve la matriz resultante final (M2), lista para compararse
     * con la matriz patrón.
     */
    public static int[][] calcularMatrizResultante(int[][] m1) {
        int[][] mt1 = multiplicarEscalar(m1, 3);
        int[][] mt2 = multiplicarEscalar(m1, 7);
        int[][] mt3 = multiplicarMatrices(mt1, mt2);
        int[][] m2 = modulo2(mt3);
        return m2;
    }

    /**
     * Compara dos matrices N x N celda por celda.
     * Devuelve true si son exactamente iguales en todas sus celdas.
     */
    public static boolean compararMatrices(int[][] resultado, int[][] patron) {
        if (resultado.length != patron.length) {
            return false;
        }
        int n = resultado.length;
        for (int i = 0; i < n; i++) {
            if (resultado[i].length != patron[i].length) {
                return false;
            }
            for (int j = 0; j < n; j++) {
                if (resultado[i][j] != patron[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }
}
