package controlador;

public class AlgoritmoMatriz {
    public static int[][] calcularM2(int[][] M1) {
        int n = M1.length;
        int[][] MT1 = new int[n][n];
        int[][] MT2 = new int[n][n];
        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                MT1[i][j] = M1[i][j] * 3;
                MT2[i][j] = M1[i][j] * 7;
            }
        }
        
        int[][] MT3 = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int suma = 0;
                for (int k = 0; k < n; k++) {
                    suma += MT1[i][k] * MT2[k][j];
                }
                MT3[i][j] = suma;
            }
        }
        
        int[][] M2 = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int mod = MT3[i][j] % 2;
                if (mod < 0) mod += 2; 
                M2[i][j] = mod;
            }
        }
        return M2;
    }
}