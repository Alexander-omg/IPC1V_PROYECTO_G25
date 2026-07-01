package vista;

import controlador.AlgoritmoMatriz;
import modelo.Patron;
import modelo.Muestra;
import modelo.ResultadoAnalisis;
import modelo.SistemaData;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;

public class VentanaAnimacion extends JDialog {
    private Muestra muestra;
    private Patron patron;
    private int[][] matrixM2;
    private int[][] matrixPatron;
    private JLabel[][] labelsM2;
    private JLabel[][] labelsPatron;
    private JLabel lblEstado;
    private PanelInvestigador panelPadre;

    public VentanaAnimacion(JFrame parent, Muestra muestra, Patron patron, PanelInvestigador panelPadre) {
        super(parent, "Procesamiento de Hilos concurrentes - Análisis", true);
        this.muestra = muestra;
        this.patron = patron;
        this.panelPadre = panelPadre;
        
        this.matrixM2 = AlgoritmoMatriz.calcularM2(muestra.getMatrizM1());
        this.matrixPatron = patron.getMatriz();
        int n = matrixM2.length;

        setLayout(new BorderLayout(10, 10));
        setSize(750, 480);
        setLocationRelativeTo(parent);

        JPanel panelCentral = new JPanel(new GridLayout(1, 2, 20, 10));
        panelCentral.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel subM2 = new JPanel(new BorderLayout());
        subM2.add(new JLabel("Matriz Resultante (M2)", JLabel.CENTER), BorderLayout.NORTH);
        JPanel gridM2 = new JPanel(new GridLayout(n, n, 3, 3));
        labelsM2 = new JLabel[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                labelsM2[i][j] = new JLabel(String.valueOf(matrixM2[i][j]), JLabel.CENTER);
                labelsM2[i][j].setOpaque(true);
                labelsM2[i][j].setBackground(Color.LIGHT_GRAY);
                labelsM2[i][j].setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
                gridM2.add(labelsM2[i][j]);
            }
        }
        subM2.add(gridM2, BorderLayout.CENTER);

        JPanel subPatron = new JPanel(new BorderLayout());
        subPatron.add(new JLabel("Matriz Patrón Registrada", JLabel.CENTER), BorderLayout.NORTH);
        JPanel gridPatron = new JPanel(new GridLayout(n, n, 3, 3));
        labelsPatron = new JLabel[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                labelsPatron[i][j] = new JLabel(String.valueOf(matrixPatron[i][j]), JLabel.CENTER);
                labelsPatron[i][j].setOpaque(true);
                labelsPatron[i][j].setBackground(Color.LIGHT_GRAY);
                labelsPatron[i][j].setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
                gridPatron.add(labelsPatron[i][j]);
            }
        }
        subPatron.add(gridPatron, BorderLayout.CENTER);

        panelCentral.add(subM2);
        panelCentral.add(subPatron);
        add(panelCentral, BorderLayout.CENTER);

        lblEstado = new JLabel("Iniciando análisis asíncrono...", JLabel.CENTER);
        lblEstado.setFont(new Font("Arial", Font.BOLD, 14));
        lblEstado.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(lblEstado, BorderLayout.SOUTH);

        ejecutarHiloAnimacion();
    }

    private void ejecutarHiloAnimacion() {
        new Thread(() -> {
            boolean exito = true;
            int n = matrixM2.length;
            
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    final int r = i;
                    final int c = j;
                    final boolean coincideCelda = (matrixM2[r][c] == matrixPatron[r][c]);
                    
                    try {
                        Thread.sleep(500); 
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }

                    SwingUtilities.invokeLater(() -> {
                        if (coincideCelda) {
                            labelsM2[r][c].setBackground(Color.GREEN);
                            labelsPatron[r][c].setBackground(Color.GREEN);
                        } else {
                            labelsM2[r][c].setBackground(Color.RED);
                            labelsPatron[r][c].setBackground(Color.RED);
                        }
                    });

                    if (!coincideCelda) {
                        exito = false; 
                        break;
                    }
                }
                if (!exito) break;
            }

            final boolean resultadoFinal = exito;
            SwingUtilities.invokeLater(() -> registrarYTerminar(resultadoFinal));
        }).start();
    }

    private void registrarYTerminar(boolean esExito) {
        String textoResultado;
        if (esExito) {
            lblEstado.setText("¡ANÁLISIS COMPLETADO! La muestra coincide plenamente.");
            lblEstado.setForeground(new Color(0, 128, 0));
            textoResultado = "Los resultados coinciden con " + patron.getNombre();
        } else {
            lblEstado.setText("¡ANÁLISIS FALLIDO! Se detectó inconsistencia celular.");
            lblEstado.setForeground(Color.RED);
            textoResultado = "No coincide con " + patron.getNombre();
        }

        muestra.setEstado("Procesado");
        if (muestra.getInvestigadorAsignado() != null) {
            int currentExp = muestra.getInvestigadorAsignado().getExperimentos();
            muestra.getInvestigadorAsignado().setExperimentos(currentExp + 1);
        }

        int idAnalisis = SistemaData.historial.size() + 1;
        String fecha = LocalDate.now().toString();
        String hora = LocalTime.now().toString().substring(0, 5);
        String invCod = (muestra.getInvestigadorAsignado() != null) ? muestra.getInvestigadorAsignado().getCodigo() : "S/A";

        ResultadoAnalisis bitacora = new ResultadoAnalisis(idAnalisis, muestra.getCodigo(), patron.getCodigo(), fecha, hora, textoResultado, invCod);
        SistemaData.historial.add(bitacora);

        panelPadre.finalizacionDeHiloNotificacion(textoResultado);
    }
}