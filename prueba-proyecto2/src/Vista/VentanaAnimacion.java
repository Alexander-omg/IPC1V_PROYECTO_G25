package Vista;

import Modelo.Patron;
import Utilidades.AlgoritmoMatrices;
import javax.swing.*;
import java.awt.*;

/**
 * Ventana emergente que muestra, en tiempo real, la comparación celda por
 * celda entre la Matriz Resultante (calculada con AlgoritmoMatrices a
 * partir de la muestra) y la Matriz Patrón seleccionada.
 *
 * Un hilo en segundo plano recorre ambas matrices fila por fila, de
 * izquierda a derecha, pintando cada celda de verde si los valores
 * coinciden o de rojo si difieren. Si encuentra una celda roja, la
 * animación se detiene de inmediato (análisis fallido). Si logra pintar
 * toda la matriz de verde, el análisis es exitoso.
 */
public class VentanaAnimacion extends JFrame {

    private final int[][] matrizResultante;
    private final int[][] matrizPatron;
    private final int n;

    private JLabel[][] celdasResultante;
    private JLabel[][] celdasPatron;
    private JLabel lblEstado;

    private boolean exito = false;
    private boolean analisisTerminado = false;

    /** Listener opcional para avisar a la ventana principal cuando termine. */
    private AnalisisListener listener;

    public interface AnalisisListener {
        void onAnalisisTerminado(boolean exito);
    }

    public VentanaAnimacion(int[][] matrizMuestra, Patron patron) {
        this.matrizResultante = AlgoritmoMatrices.calcularMatrizResultante(matrizMuestra);
        this.matrizPatron = patron.getMatriz();
        this.n = matrizResultante.length;

        setTitle("Análisis en proceso - Patrón: " + patron.getNombre());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        construirInterfaz();
        pack();
        setLocationRelativeTo(null);
    }

    public void setAnalisisListener(AnalisisListener listener) {
        this.listener = listener;
    }

    public boolean isExito() {
        return exito;
    }

    public boolean isAnalisisTerminado() {
        return analisisTerminado;
    }

    private void construirInterfaz() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel panelMatrices = new JPanel(new GridLayout(1, 2, 20, 0));

        JPanel panelResultante = new JPanel();
        panelResultante.setLayout(new BorderLayout());
        panelResultante.add(new JLabel("Matriz Resultante", SwingConstants.CENTER),
            BorderLayout.NORTH);
        celdasResultante = crearGrid(matrizResultante);
        panelResultante.add(envolverGrid(celdasResultante), BorderLayout.CENTER);

        JPanel panelPatron = new JPanel();
        panelPatron.setLayout(new BorderLayout());
        panelPatron.add(new JLabel("Matriz Patrón", SwingConstants.CENTER),
            BorderLayout.NORTH);
        celdasPatron = crearGrid(matrizPatron);
        panelPatron.add(envolverGrid(celdasPatron), BorderLayout.CENTER);

        panelMatrices.add(panelResultante);
        panelMatrices.add(panelPatron);

        lblEstado = new JLabel("Analizando...", SwingConstants.CENTER);
        lblEstado.setFont(lblEstado.getFont().deriveFont(Font.BOLD, 16f));

        panelPrincipal.add(panelMatrices, BorderLayout.CENTER);
        panelPrincipal.add(lblEstado, BorderLayout.SOUTH);

        setContentPane(panelPrincipal);
    }

    private JLabel[][] crearGrid(int[][] matriz) {
        int filas = matriz.length;
        JLabel[][] grid = new JLabel[filas][filas];
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < filas; j++) {
                JLabel celda = new JLabel(String.valueOf(matriz[i][j]), SwingConstants.CENTER);
                celda.setOpaque(true);
                celda.setBackground(Color.LIGHT_GRAY);
                celda.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
                celda.setPreferredSize(new Dimension(35, 35));
                grid[i][j] = celda;
            }
        }
        return grid;
    }

    private JPanel envolverGrid(JLabel[][] grid) {
        int filas = grid.length;
        JPanel panel = new JPanel(new GridLayout(filas, filas));
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < filas; j++) {
                panel.add(grid[i][j]);
            }
        }
        return panel;
    }

    /**
     * Inicia el hilo de animación. Debe llamarse después de hacer
     * setVisible(true) sobre la ventana.
     */
    public void iniciarAnimacion() {
        Thread hiloAnimacion = new Thread(this::ejecutarAnimacion);
        hiloAnimacion.start();
    }

    private void ejecutarAnimacion() {
        boolean huboDiferencia = false;

        for (int i = 0; i < n && !huboDiferencia; i++) {
            for (int j = 0; j < n; j++) {
                boolean coincide = matrizResultante[i][j] == matrizPatron[i][j];
                final int fi = i;
                final int fj = j;
                final boolean coincideFinal = coincide;

                SwingUtilities.invokeLater(() -> {
                    Color color = coincideFinal ? Color.GREEN : Color.RED;
                    celdasResultante[fi][fj].setBackground(color);
                    celdasPatron[fi][fj].setBackground(color);
                });

                try {
                    Thread.sleep(500);
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                }

                if (!coincide) {
                    huboDiferencia = true;
                    break;
                }
            }
        }

        exito = !huboDiferencia;
        analisisTerminado = true;

        SwingUtilities.invokeLater(() -> {
            if (exito) {
                lblEstado.setText("ÉXITO: la muestra coincide con el patrón.");
                lblEstado.setForeground(new Color(0, 128, 0));
            } else {
                lblEstado.setText("FALLO: la muestra no coincide con el patrón.");
                lblEstado.setForeground(Color.RED);
            }
            if (listener != null) {
                listener.onAnalisisTerminado(exito);
            }
        });
    }
}