package PROYECTO2.vista;

import PROYECTO2.controlador.ControladorMuestra;
import PROYECTO2.controlador.ControladorPatrones;
import PROYECTO2.controlador.ControladorResultados;

/**
 * Ventana principal del módulo de Investigador. Muestra dos pestañas:
 * "Análisis" (para realizar experimentos sobre muestras asignadas) y
 * "Resultados" (historial de análisis realizados por este investigador).
 */
public class PanelInvestigador extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PanelInvestigador.class.getName());

    private final String codigoInvestigador;
    private final ControladorMuestra controladorMuestra;
    private final ControladorPatrones controladorPatrones;
    private final ControladorResultados controladorResultados;

    private AnalisisExperimentos panelAnalisis;
    private HistorialResultados panelResultados;

    /**
     * Crea la ventana del investigador con sesión activa, usando los
     * controladores compartidos con el resto de la aplicación.
     */
    public PanelInvestigador(String codigoInvestigador,
                              ControladorMuestra controladorMuestra,
                              ControladorPatrones controladorPatrones,
                              ControladorResultados controladorResultados) {
        this.codigoInvestigador = codigoInvestigador;
        this.controladorMuestra = controladorMuestra;
        this.controladorPatrones = controladorPatrones;
        this.controladorResultados = controladorResultados;
        initComponents();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     */
    @SuppressWarnings("unchecked")
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Investigación - IPC Quimik (" + codigoInvestigador + ")");

        javax.swing.JPanel panelSuperior = new javax.swing.JPanel(new java.awt.BorderLayout());
        javax.swing.JLabel lblInvestigador = new javax.swing.JLabel(
            "Investigador " + codigoInvestigador);
        lblInvestigador.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 8, 8, 8));
        javax.swing.JButton btnCerrarSesion = new javax.swing.JButton("Cerrar sesión");
        btnCerrarSesion.addActionListener(this::btnCerrarSesionActionPerformed);

        panelSuperior.add(lblInvestigador, java.awt.BorderLayout.WEST);
        panelSuperior.add(btnCerrarSesion, java.awt.BorderLayout.EAST);

        javax.swing.JTabbedPane tabs = new javax.swing.JTabbedPane();

        panelAnalisis = new AnalisisExperimentos(codigoInvestigador,
            controladorMuestra, controladorPatrones, controladorResultados);
        panelResultados = new HistorialResultados(codigoInvestigador,
            controladorResultados);

        tabs.addTab("Análisis", panelAnalisis);
        tabs.addTab("Resultados", panelResultados);

        // Al cambiar a la pestaña "Resultados", se refresca la tabla
        // para reflejar cualquier análisis hecho mientras se estaba en
        // la pestaña de "Análisis".
        tabs.addChangeListener(e -> {
            if (tabs.getSelectedComponent() == panelResultados) {
                panelResultados.cargarResultados();
            }
        });

        setLayout(new java.awt.BorderLayout());
        add(panelSuperior, java.awt.BorderLayout.NORTH);
        add(tabs, java.awt.BorderLayout.CENTER);

        setSize(650, 500);
    }

    private void btnCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {
        new Login().setVisible(true);
        this.dispose();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}